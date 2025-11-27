package latihan4_isp.good;

// Gambar hanya butuh kemampuan untuk dibaca (dilihat) dan di-resize
public class ImageDocument implements Readable, Resizable {

    @Override
    public void read() {
        System.out.println("GOOD: Melihat gambar.");
    }

    @Override
    public void resize(int width, int height) {
        System.out.println("GOOD: Mengubah ukuran gambar menjadi " + width + "x" + height);
    }
    // Tidak ada method edit, print, atau calculate yang tidak perlu!
}