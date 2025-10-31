/**
 * Kelas objek parameter (Parameter Object) untuk mengemas data yang terkait
 * dengan pengecekan tahun.
 * Bertujuan untuk menyederhanakan signature method.
 */
public class YearData {
    private final int year;
    private final String label;

    /**
     * Konstruktor untuk YearData.
     * @param year Nilai tahun yang akan dicek.
     * @param label Label atau prefix yang akan digunakan saat mencetak hasil.
     */
    public YearData(int year, String label) {
        this.year = year;
        this.label = label;
    }

    /**
     * Mengambil nilai tahun.
     * @return Tahun.
     */
    public int getYear() { return year; }

    /**
     * Mengambil label output.
     * @return Label/prefix output.
     */
    public String getLabel() { return label; }
}