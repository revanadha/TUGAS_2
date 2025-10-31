
/**
 * Kelas ini bertanggung jawab untuk memformat dan mencetak hasil
 * pengecekan Tahun Kabisat ke konsol.
 * Implementasi mengikuti prinsip Refactoring: Move Method/Field dan Introduce Parameter Object.
 */
public class OutputPrinter {

    private final ITahunChecker checker;

    /**
     * Konstruktor untuk OutputPrinter.
     * Membutuhkan implementasi ITahunChecker untuk melakukan pengecekan.
     * @param checker Objek yang mengimplementasikan logika pengecekan tahun kabisat.
     */
    public OutputPrinter(ITahunChecker checker) {
        this.checker = checker;
    }

    /**
     * Mencetak hasil pengecekan Tahun Kabisat.
     * Menggunakan objek YearData untuk mendapatkan tahun dan label output.
     * @param data Objek YearData yang berisi tahun yang akan dicek dan label untuk output.
     */
    // --- Refactoring: Introduce Parameter Object ---
    // Mengubah parameter dari (int tahun) menjadi (YearData data)
    public void printResult(YearData data) {
        int year = data.getYear();
        boolean result = checker.isLeapYear(year);

        if (result) {
            System.out.println(data.getLabel() + year + " adalah Tahun Kabisat.");
        } else if (year > 0) {
            System.out.println(data.getLabel() + year + " BUKAN Tahun Kabisat.");
        }
    }
}