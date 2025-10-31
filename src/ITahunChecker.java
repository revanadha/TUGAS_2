/**
 * Refactoring: Extract Interface.
 * Mendefinisikan kontrak untuk pengecekan tahun. Kelas-kelas lain, seperti
 */
public interface ITahunChecker {

    /**
     * Refactoring: Rename Method (dari 'cekApakahKabisat' menjadi 'isLeapYear').
     * Melakukan pengecekan apakah suatu tahun merupakan tahun kabisat.
     *
     * @param year Tahun yang akan dicek.
     * @return true jika tahun adalah kabisat, false jika bukan (atau jika input tidak valid).
     */
    boolean isLeapYear(int year);
}