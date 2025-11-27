package latihan4_isp.good;

// Spreadsheet butuh kemampuan untuk dibaca, diedit, dicetak, dan dihitung
public class SpreadsheetDocument implements Readable, Editable, Printable, Calculable {

    @Override
    public void read() {
        System.out.println("GOOD: Membaca spreadsheet.");
    }

    @Override
    public void edit(String content) {
        System.out.println("GOOD: Mengedit sel dengan: " + content);
    }

    @Override
    public void print() {
        System.out.println("GOOD: Mencetak spreadsheet.");
    }

    @Override
    public void calculate(String formula) {
        System.out.println("GOOD: Menghitung formula: " + formula);
    }
    // Tidak ada method resize yang tidak perlu!
}