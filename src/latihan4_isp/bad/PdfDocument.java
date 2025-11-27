package latihan4_isp.bad;

public class PdfDocument implements Document {

    @Override
    public void read() {
        System.out.println("BAD: Membaca dokumen PDF.");
    }

    @Override
    public void print() {
        System.out.println("BAD: Mencetak dokumen PDF.");
    }

    // Method ini tidak relevan untuk PDF, tapi dipaksa untuk diimplementasi
    @Override
    public void edit(String content) {
        throw new UnsupportedOperationException("ERROR: Dokumen PDF tidak bisa diedit.");
    }

    // Method ini tidak relevan untuk PDF, tapi dipaksa untuk diimplementasi
    @Override
    public void calculate(String formula) {
        throw new UnsupportedOperationException("ERROR: Dokumen PDF tidak bisa melakukan kalkulasi.");
    }

    // Method ini tidak relevan untuk PDF, tapi dipaksa untuk diimplementasi
    @Override
    public void resize(int width, int height) {
        throw new UnsupportedOperationException("ERROR: Dokumen PDF tidak bisa di-resize.");
    }
}