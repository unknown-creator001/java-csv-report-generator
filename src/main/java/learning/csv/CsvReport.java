package learning.csv;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.io.*;
import java.util.*;

/**
 * Streaming file reader and report builder. Only the ID set and small report
 * remain in memory; the entire CSV is never loaded into a list.
 */
public final class CsvReport {
    public enum Category { FOOD, TRANSPORT, HOUSING, UTILITIES, OTHER }

    /** Immutable snapshots make it safe to return results to callers. */
    public record Report(int accepted, int rejected, Map<Category,BigDecimal> totals, List<String> errors) {
        public Report {
            totals=Collections.unmodifiableMap(new TreeMap<>(totals));
            errors=List.copyOf(errors);
        }
        public BigDecimal grandTotal(){
            // BigDecimal is immutable; reduce accumulates exact decimal values.
            return totals.values().stream().reduce(BigDecimal.ZERO.setScale(2),BigDecimal::add);
        }
    }

    /**
     * Header errors stop the import. Bad data rows are rejected individually.
     * Only successfully validated IDs count as seen; first valid row wins.
     */
    public Report read(Path input) throws IOException {
        Set<String> seen=new HashSet<>();
        Map<Category,BigDecimal> totals=new EnumMap<>(Category.class);
        List<String> errors=new ArrayList<>();
        int accepted=0,rejected=0,lineNo=1;
        // try-with-resources closes the descriptor on success or exception.
        try(BufferedReader reader=Files.newBufferedReader(input,StandardCharsets.UTF_8)){
            if(!"id,category,amount".equals(reader.readLine()))throw new IOException("Expected header id,category,amount");
            String line;
            while((line=reader.readLine())!=null){
                lineNo++;
                try{
                    String[] parts=line.split(",",-1); // preserve empty final fields
                    if(parts.length!=3)throw new IllegalArgumentException("Expected three fields");
                    String id=parts[0].strip();
                    if(!id.matches("[A-Za-z0-9_-]{1,40}"))throw new IllegalArgumentException("Invalid ID");
                    Category category=Category.valueOf(parts[1].strip().toUpperCase(Locale.ROOT));
                    BigDecimal amount=new BigDecimal(parts[2].strip()).setScale(2,java.math.RoundingMode.UNNECESSARY);
                    if(amount.signum()<=0)throw new IllegalArgumentException("Amount must be positive");
                    if(!seen.add(id))throw new IllegalArgumentException("Duplicate ID");
                    totals.merge(category,amount,BigDecimal::add);
                    accepted++;
                }catch(IllegalArgumentException|ArithmeticException e){
                    rejected++;
                    // Limit stored diagnostics to 100; keep accurate reject count.
                    if(errors.size()<100)errors.add("Line "+lineNo+": invalid or duplicate row");
                }
            }
        }
        return new Report(accepted,rejected,totals,errors);
    }

    /** Output contains only controlled enum labels and numeric values. */
    public void write(Path output,Report report) throws IOException{
        Path parent=output.toAbsolutePath().getParent();
        if(parent!=null)Files.createDirectories(parent);
        try(BufferedWriter writer=Files.newBufferedWriter(output,StandardCharsets.UTF_8)){
            writer.write("category,total\n");
            for(var entry:report.totals().entrySet()){
                writer.write(entry.getKey()+","+entry.getValue().toPlainString()+"\n");
            }
            writer.write("TOTAL,"+report.grandTotal().toPlainString()+"\n");
        }
    }
}
