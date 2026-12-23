package learning.csv;

import java.nio.file.*;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class CsvReportTest {
    @TempDir Path folder;
    final CsvReport csv=new CsvReport();

    @Test void validatesDeduplicatesAndAggregates()throws Exception{
        Path input=Files.writeString(folder.resolve("input.csv"),"id,category,amount\nA,FOOD,12.50\nB,food,7.50\nA,FOOD,99\nC,OTHER,-1\nD,OTHER,1.001\nE,TRANSPORT,3\n");
        var report=csv.read(input);
        assertEquals(3,report.accepted());assertEquals(3,report.rejected());
        assertEquals(new BigDecimal("20.00"),report.totals().get(CsvReport.Category.FOOD));
        assertEquals(new BigDecimal("23.00"),report.grandTotal());
        Path output=folder.resolve("report.csv");csv.write(output,report);
        assertTrue(Files.readString(output).contains("TOTAL,23.00"));
    }
    @Test void rejectsBadHeader()throws Exception{
        Path input=Files.writeString(folder.resolve("wrong.csv"),"wrong,header\n");
        assertThrows(java.io.IOException.class,()->csv.read(input));
    }
    @Test void invalidFirstOccurrenceDoesNotConsumeId()throws Exception{
        Path input=Files.writeString(folder.resolve("retry.csv"),"id,category,amount\nX,FOOD,0\nX,FOOD,1.20\n");
        var result=csv.read(input);
        assertEquals(1,result.accepted());assertEquals(new BigDecimal("1.20"),result.grandTotal());
        assertThrows(UnsupportedOperationException.class,()->result.totals().clear());
    }
}
