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
        // TODO: Validate header, process each row with buffered reader, aggregate accepted rows and count rejects.
        throw new UnsupportedOperationException("TODO implementation");
    }

    /** Output contains only controlled enum labels and numeric values. */
    public void write(Path output,Report report) throws IOException{
        // TODO: Create parent folder and export category totals and grand total.
        throw new UnsupportedOperationException("TODO implementation");
    }
}
