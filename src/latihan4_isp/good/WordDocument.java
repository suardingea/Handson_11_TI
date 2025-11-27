package latihan4_isp.good;

// Word butuh kemampuan untuk dibaca, diedit, dan dicetak
public class WordDocument implements Readable, Editable, Printable {

    @Override
    public void read() {
        System.out.println("GOOD: Membaca dokumen Word.");
    }

    @Override
    public void edit(String content) {
        System.out.println("GOOD: Mengedit dokumen Word dengan: " + content);
    }

    @Override
    public void print() {
        System.out.println("GOOD: Mencetak dokumen Word.");
    }
    // Tidak ada method calculate atau resize yang tidak perlu!
}