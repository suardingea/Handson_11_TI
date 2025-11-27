
package latihan4_isp;

import latihan4_isp.bad.Document;
import latihan4_isp.bad.WordDocument;

import latihan4_isp.good.Printable;
import latihan4_isp.good.Calculable;
import latihan4_isp.good.Resizable;

// catatan: jangan import latihan4_isp.good.WordDocument (nama sama -> collision)
import latihan4_isp.good.PdfDocument;
import latihan4_isp.good.SpreadsheetDocument;
import latihan4_isp.good.ImageDocument;

public class ISPPractice {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("=== DEMONSTRASI INTERFACE SEGREGATION PRINCIPLE (ISP) ===");
        System.out.println("========================================\n");

        // BAGIAN 1: BAD DESIGN
        System.out.println("----- 1. MASALAH DENGAN FAT INTERFACE -----");
        Document badWordDoc = new WordDocument();
        badWordDoc.read();
        badWordDoc.edit("Ini konten baru.");
        badWordDoc.print();

        System.out.println("\nMencoba memanggil method yang tidak relevan pada WordDocument...");
        try {
            badWordDoc.calculate("10+5");
        } catch (UnsupportedOperationException e) {
            System.out.println("TERJADI ERROR: " + e.getMessage());
            System.out.println(">> Ini buruk karena baru ketahuan saat runtime.\n");
        }

        // BAGIAN 2: GOOD DESIGN
        System.out.println("----- 2. SOLUSI DENGAN SEGREGATED INTERFACES -----");

        // gunakan fully-qualified name untuk menghindari bentrok import
        latihan4_isp.good.WordDocument goodWordDoc = new latihan4_isp.good.WordDocument();
        PdfDocument goodPdfDoc = new PdfDocument();
        SpreadsheetDocument goodSheet = new SpreadsheetDocument();
        ImageDocument goodImage = new ImageDocument();

        System.out.println("\n--- Proses Cetak ---");
        printAnyDocument(goodWordDoc);
        printAnyDocument(goodPdfDoc);
        printAnyDocument(goodSheet);

        System.out.println("\n--- Proses Kalkulasi ---");
        performCalculation(goodSheet);

        System.out.println("\n--- Proses Resize ---");
        resizeImage(goodImage);

        System.out.println("\n========================================");
        System.out.println("=== KESIMPULAN ===");
        System.out.println("Desain yang baik lebih aman dan fleksibel.");
        System.out.println("========================================");
    }

    public static void printAnyDocument(Printable doc) {
        doc.print();
    }

    public static void performCalculation(Calculable calculator) {
        calculator.calculate("SUM(A1:A10)");
    }

    public static void resizeImage(Resizable image) {
        image.resize(1024, 768);
    }
}
