/**
 * Implementasi konkret dari {@link ITahunChecker} yang berisi logika
 * sebenarnya untuk menentukan apakah suatu tahun adalah kabisat.
 * Kelas ini telah di-refactor menggunakan Extract Method, Rename Method/Variable,
 * dan Inline Variable.
 */
public class TahunKabisatImpl implements ITahunChecker {

    // ... (JavaDoc untuk private methods: isDivisibleBy4, isDivisibleBy100, isDivisibleBy400)
    private boolean isDivisibleBy4(int year) {
        return year % 4 == 0;
    }

    private boolean isDivisibleBy100(int year) {
        return year % 100 == 0;
    }

    private boolean isDivisibleBy400(int year) {
        return year % 400 == 0;
    }

    /**
     * Menentukan apakah suatu tahun adalah tahun kabisat sesuai dengan kontrak
     * dari {@link ITahunChecker}.
     * Sebuah tahun adalah kabisat jika habis dibagi 4 TAPI TIDAK habis dibagi 100,
     * KECUALI jika tahun tersebut habis dibagi 400.
     * Juga menangani input tahun yang tidak valid (<= 0).
     *
     * @param year Tahun yang akan dicek.
     * @return true jika tahun adalah kabisat, false jika bukan atau input tidak valid.
     */
    @Override
    public boolean isLeapYear(int year) {
     // Rename Method: t -> year
            if (year <= 0) {
                System.err.println("Input tahun tidak valid.");
                return false;
            }
            return (isDivisibleBy4(year) && !isDivisibleBy100(year)) || isDivisibleBy400(year);
    }
}