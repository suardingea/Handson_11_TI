package latihan4_isp.bad;

public class ImageDocument implements Document {

    @Override
    public void read() {
        System.out.println("BAD: Melihat gambar.");
    }

    @Override
    public void resize(int width, int height) {
        System.out.println("BAD: Mengubah ukuran gambar menjadi " + width + "x" + height);
    }

    // Method ini tidak relevan untuk Image, tapi dipaksa untuk diimplementasi
    @Override
    public void edit(String content) {
        throw new UnsupportedOperationException("ERROR: Gambar tidak bisa diedit dengan string.");
    }

    // Method ini tidak relevan untuk Image, tapi dipaksa untuk diimplementasi
    @Override
    public void print() {
        throw new UnsupportedOperationException("ERROR: Gambar tidak untuk dicetak.");
    }

    // Method ini tidak relevan untuk Image, tapi dipaksa untuk diimplementasi
    @Override
    public void calculate(String formula) {
        throw new UnsupportedOperationException("ERROR: Gambar tidak bisa melakukan kalkulasi.");
    }
}