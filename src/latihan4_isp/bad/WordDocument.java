package latihan4_isp.bad;

public class WordDocument implements Document {

    @Override
    public void read() {
        System.out.println("Reading Word (BAD)...");
    }

    @Override
    public void edit(String content) {
        System.out.println("Editing Word (BAD): " + content);
    }

    @Override
    public void print() {
        System.out.println("Printing Word (BAD)...");
    }

    @Override
    public void calculate(String formula) {
        throw new UnsupportedOperationException("Word tidak mendukung calculate()");
    }

    @Override
    public void resize(int width, int height) {
        throw new UnsupportedOperationException("Word tidak mendukung resize()");
    }
}