package strukturdata;

import model.Putusan;
import java.time.LocalDate;
import java.util.List;

public class CompositeIndexPutusanTest {

    private static Putusan buatPutusan(
            String caseId,
            String jenis,
            String pengadilan) {

        return new Putusan(
                caseId,
                "12/Pid.Sus/2026/PN",
                pengadilan,
                LocalDate.of(2026, 1, 10),
                "Terdakwa-" + caseId,
                jenis,
                10.5,
                "Pasal 112",
                "Pasal 112",
                60,
                48,
                100000000L,
                "Barang bukti narkotika",
                "Keadaan memberatkan",
                "Keadaan meringankan",
                "Halaman 1-10"
        );
    }

    public static void main(String[] args) {

        CompositeIndexPutusan index = new CompositeIndexPutusan();

        System.out.println("===== PENGUJIAN COMPOSITE INDEX =====");

        // 1. Pengujian penambahan data
        Putusan p1 = buatPutusan("P001", "Sabu", "PN Kendari");
        Putusan p2 = buatPutusan("P002", "Sabu", "PN Kendari");
        Putusan p3 = buatPutusan("P003", "Ganja", "PN Kendari");

        boolean tambah1 = index.tambah(p1);
        boolean tambah2 = index.tambah(p2);
        boolean tambah3 = index.tambah(p3);

        System.out.println("1. Penambahan data: "
                + (tambah1 && tambah2 && tambah3));
        System.out.println("   Jumlah data: " + index.jumlahData());
        System.out.println("   Jumlah kunci: " + index.jumlahKunci());

        // 2. Pencarian dengan normalisasi huruf dan spasi
        List<Putusan> hasil = index.cari("  SABU  ", " pn kendari ");

        boolean pencarianBerhasil = hasil.size() == 2;

        System.out.println("\n2. Pencarian dengan normalisasi: "
                + pencarianBerhasil);
        System.out.println("   Jumlah hasil: " + hasil.size());

        // 3. Pencarian kombinasi berbeda
        List<Putusan> hasilGanja = index.cari("Ganja", "PN Kendari");
        boolean kombinasiBerhasil = hasilGanja.size() == 1
                && hasilGanja.get(0).getCaseId().equals("P003");

        System.out.println("\n3. Pencarian kombinasi berbeda: "
                + kombinasiBerhasil);

        // 4. Pencarian data yang tidak tersedia
        boolean tidakDitemukan = index.cari(
                "Ekstasi", "PN Kendari"
        ).isEmpty();

        System.out.println("\n4. Pencarian data tidak tersedia: "
                + tidakDitemukan);

        // 5. Pengujian duplikasi Case ID
        Putusan duplikat = buatPutusan(
                "P001", "Sabu", "PN Kendari"
        );

        boolean duplikatDitolak = !index.tambah(duplikat);

        System.out.println("\n5. Penolakan data duplikat: "
                + duplikatDitolak);

        // 6. Pengujian penghapusan
        boolean hapusBerhasil = index.hapus(p1);
        boolean dataTerhapus = index.cari(
                "Sabu", "PN Kendari"
        ).size() == 1;

        System.out.println("\n6. Penghapusan data: "
                + (hapusBerhasil && dataTerhapus));
        System.out.println("   Jumlah data setelah hapus: "
                + index.jumlahData());

        // 7. Pengujian input tidak valid
        boolean nullDitolak = !index.tambah(null);
        boolean inputKosong = index.cari("", "PN Kendari").isEmpty();
        boolean inputNull = index.cari(null, "PN Kendari").isEmpty();

        System.out.println("\n7. Validasi input tidak valid: "
                + (nullDitolak && inputKosong && inputNull));

        // 8. Pengujian invariant
        boolean invariant = index.validateInvariant();

        System.out.println("\n8. Validasi invariant: " + invariant);

        // 9. Pengujian clear
        index.clear();

        boolean clearBerhasil = index.jumlahData() == 0
                && index.jumlahKunci() == 0
                && index.validateInvariant();

        System.out.println("\n9. Pengujian clear: " + clearBerhasil);

        // Kesimpulan
        boolean semuaBerhasil = tambah1 && tambah2 && tambah3
                && pencarianBerhasil
                && kombinasiBerhasil
                && tidakDitemukan
                && duplikatDitolak
                && hapusBerhasil
                && dataTerhapus
                && nullDitolak
                && inputKosong
                && inputNull
                && invariant
                && clearBerhasil;

        if (semuaBerhasil) {
            System.out.println("\nSTATUS: PENGUJIAN BERHASIL");
        } else {
            throw new AssertionError(
                    "Pengujian Composite Index gagal."
            );
        }
    }
}
