package learning.csv;

import java.nio.file.Path;
import java.nio.file.Files;

/** Small command-line adapter. Business processing is independently testable. */
public final class App {
    public static void main(String[] args) throws Exception {
        if(args.length!=2){System.err.println("Usage: App input.csv output.csv");return;}
        Path input=Path.of(args[0]),output=Path.of(args[1]);
        if(input.toAbsolutePath().normalize().equals(output.toAbsolutePath().normalize())
                || (Files.exists(output)&&Files.isSameFile(input,output)))
            throw new IllegalArgumentException("Input and output must differ.");
        CsvReport processor=new CsvReport();
        var report=processor.read(input);
        processor.write(output,report);
        System.out.printf("Accepted %d; rejected %d; total %s%n",report.accepted(),report.rejected(),report.grandTotal());
        report.errors().forEach(System.err::println);
    }
}
