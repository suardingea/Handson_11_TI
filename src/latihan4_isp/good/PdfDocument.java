package latihan4_isp.good;

// PDF hanya butuh kemampuan untuk dibaca dan dicetak
public class PdfDocument implements Readable, Printable {

    @Override
    public void read() {
        System.out.println("GOOD: Membaca dokumen PDF.");
    }

    @Override
    public void print() {
        System.out.println("GOOD: Mencetak dokumen PDF.");
    }
    // Tidak ada method edit, calculate, atau resize yang tidak perlu!
}