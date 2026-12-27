
package strukturdata;

import model.Putusan;
import audit.AuditService;
import strukturdata.graph.GraphPutusan;
import strukturdata.graph.KruskalMST;
import strukturdata.tree.BinaryTree;
import strukturdata.tree.BSTPutusan;
import strukturdata.tree.AVLPutusan;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

public class PutusanManager {

    private StrukturDataUtama<Putusan> dataPutusan;
    private CompositeIndexPutusan compositeIndex;
    private AuditService audit;
    private Scanner input;

    public PutusanManager(Scanner input) {
        this.input = input;
        this.dataPutusan = new StrukturDataUtama<>();
        this.compositeIndex = new CompositeIndexPutusan();
        this.audit = new AuditService();

        muatDataAwal();
    }

    // Mengimpor data CSV ketika aplikasi dimulai
    private void muatDataAwal() {
        try {
            CSVImporter importer = new CSVImporter();

            CSVImporter.ImportResult hasil =
                    importer.importCSV("data/putusan-50.csv", dataPutusan);
            // Membangun Composite Index dari seluruh data awal
            for (int i = 0; i < dataPutusan.size(); i++) {
                compositeIndex.tambah(dataPutusan.get(i));
            }

            System.out.println("\n===== IMPOR DATA AWAL =====");
            System.out.println("Data berhasil: " + hasil.getBerhasil());
            System.out.println("Data gagal   : " + hasil.getGagal());
            System.out.println("Total data   : " + dataPutusan.size());

            audit.catatAktivitas(
                    "IMPOR",
                    "Mengimpor " + hasil.getBerhasil() + " data putusan"
            );

        } catch (IOException e) {
            System.out.println("Gagal mengimpor CSV: " + e.getMessage());
            System.out.println("Aplikasi tetap dapat digunakan.");
        }
    }

    // Menyimpan seluruh data Linked List ke file CSV
    private void simpanDataKeCSV() {
        try {
            CSVExporter exporter = new CSVExporter();

            exporter.exportCSV(
                    "data/putusan-50.csv",
                    dataPutusan
            );

            System.out.println("Data berhasil disimpan ke CSV.");

        } catch (IOException e) {
            System.out.println("Gagal menyimpan data CSV: " + e.getMessage());
        }
    }

    // Menambahkan data putusan
    public void tambahPutusan(Putusan putusan) {
        if (cariIndeks(putusan.getCaseId()) != -1) {
            System.out.println("Case ID sudah digunakan.");
            return;
        }

        dataPutusan.add(putusan);
        compositeIndex.tambah(putusan);

        System.out.println("Data putusan berhasil ditambahkan.");

        audit.catatAktivitas(
                "TAMBAH",
                "Menambahkan putusan " + putusan.getCaseId()
        );

        simpanDataKeCSV();
    }

    // Menampilkan seluruh data
    public void tampilkanPutusan() {
        System.out.println("\n===== DAFTAR DATA PUTUSAN =====");

        if (dataPutusan.isEmpty()) {
            System.out.println("Belum ada data putusan.");
            return;
        }

        for (int i = 0; i < dataPutusan.size(); i++) {
            System.out.println("\nData ke-" + (i + 1));
            System.out.println(dataPutusan.get(i));
        }

        System.out.println("\nTotal data: " + dataPutusan.size());
    }

    // Menghitung jumlah data
    public int jumlahPutusan() {
        return dataPutusan.size();
    }

    // Mencari indeks berdasarkan Case ID
    private int cariIndeks(String caseId) {
        for (int i = 0; i < dataPutusan.size(); i++) {
            if (dataPutusan.get(i).getCaseId()
                    .equalsIgnoreCase(caseId)) {
                return i;
            }
        }

        return -1;
    }

    // Fitur pencarian berdasarkan beberapa kategori
    private void cariPutusan() {
        System.out.println("\n===== PENCARIAN PUTUSAN =====");
        System.out.println("1. Case ID");
        System.out.println("2. Nomor perkara");
        System.out.println("3. Nama pengadilan");
        System.out.println("4. Kode terdakwa");
        System.out.println("5. Jenis narkotika");

        System.out.print("Pilih kategori pencarian: ");
        String pilihan = input.nextLine().trim();

        System.out.print("Masukkan kata kunci: ");
        String kataKunci = input.nextLine().trim();

        if (kataKunci.isEmpty()) {
            System.out.println("Kata kunci tidak boleh kosong.");
            return;
        }

        int jumlahDitemukan = 0;

        for (int i = 0; i < dataPutusan.size(); i++) {
            Putusan p = dataPutusan.get(i);
            String nilai = "";

            switch (pilihan) {
                case "1":
                    nilai = p.getCaseId();
                    break;
                case "2":
                    nilai = p.getNomorPerkara();
                    break;
                case "3":
                    nilai = p.getPengadilan();
                    break;
                case "4":
                    nilai = p.getTerdakwaKode();
                    break;
                case "5":
                    nilai = p.getJenisNarkotika();
                    break;
                default:
                    System.out.println("Pilihan kategori tidak valid.");
                    return;
            }

            if (nilai != null &&
                    nilai.toLowerCase().contains(kataKunci.toLowerCase())) {
                jumlahDitemukan++;
                System.out.println("\nHasil ke-" + jumlahDitemukan);
                System.out.println(p);
            }
        }

        System.out.println("\nTotal putusan ditemukan: " + jumlahDitemukan);

        audit.catatAktivitas(
                "CARI",
                "Pencarian kategori " + pilihan
                        + " dengan kata kunci: " + kataKunci
                        + ". Hasil: " + jumlahDitemukan
        );
    }

    // Fitur penghapusan
    private void hapusPutusan() {
        System.out.println("\n===== HAPUS DATA PUTUSAN =====");

        System.out.print("Masukkan Case ID: ");
        String caseId = input.nextLine().trim();

        int indeks = cariIndeks(caseId);

        if (indeks == -1) {
            System.out.println("Data tidak ditemukan.");
            return;
        }

        Putusan dihapus = dataPutusan.remove(indeks);
        compositeIndex.hapus(dihapus);

        System.out.println("Data berhasil dihapus:");
        System.out.println(dihapus);

        audit.catatAktivitas(
                "HAPUS",
                "Menghapus putusan " + caseId
        );

        simpanDataKeCSV();
    }


    // Menu ekspor hasil pencarian dan laporan
    private void menuEkspor() {
        System.out.println("\n===== EKSPOR DATA DAN LAPORAN =====");
        System.out.println("1. Ekspor hasil pencarian");
        System.out.println("2. Ekspor laporan seluruh putusan");
        System.out.print("Pilih jenis ekspor: ");

        int pilihan = bacaAngka();

        List<Putusan> daftar = new ArrayList<>();
        String judul;

        if (pilihan == 1) {
            System.out.print("Masukkan Case ID: ");
            String caseId = input.nextLine().trim();

            int indeks = cariIndeks(caseId);

            if (indeks == -1) {
                System.out.println("Data putusan tidak ditemukan.");
                return;
            }

            daftar.add(dataPutusan.get(indeks));
            judul = "HASIL PENCARIAN PUTUSAN";

        } else if (pilihan == 2) {
            for (int i = 0; i < dataPutusan.size(); i++) {
                daftar.add(dataPutusan.get(i));
            }

            judul = "LAPORAN SELURUH PUTUSAN";

        } else {
            System.out.println("Pilihan tidak tersedia.");
            return;
        }

        System.out.println("\nFormat ekspor:");
        System.out.println("1. CSV");
        System.out.println("2. TXT");
        System.out.print("Pilih format: ");

        int format = bacaAngka();

        if (format != 1 && format != 2) {
            System.out.println("Format tidak tersedia.");
            return;
        }

        System.out.print("Masukkan lokasi dan nama file: ");
        String lokasi = input.nextLine().trim();

        if (lokasi.isEmpty()) {
            System.out.println("Lokasi file tidak boleh kosong.");
            return;
        }

        String ekstensi = format == 1 ? ".csv" : ".txt";

        if (!lokasi.toLowerCase().endsWith(ekstensi)) {
            lokasi += ekstensi;
        }

        try {
            CSVExporter exporter = new CSVExporter();

            if (format == 1) {
                exporter.exportCSV(lokasi, daftar);
            } else {
                exporter.exportTXT(lokasi, daftar, judul);
            }

            System.out.println("\nEkspor berhasil!");
            System.out.println("Lokasi file: " + lokasi);
            System.out.println("Jumlah data: " + daftar.size());

            audit.catatAktivitas(
                    "EKSPOR",
                    judul + " ke " + lokasi +
                    ". Jumlah data: " + daftar.size()
            );

        } catch (IOException e) {
            System.out.println("Gagal menyimpan file: " + e.getMessage());
        } catch (SecurityException e) {
            System.out.println("Tidak memiliki izin menyimpan file: " +
                    e.getMessage());
        }
    }
    // Filter putusan berdasarkan beberapa kriteria
    private void filterPutusan() {
        System.out.println("\n===== FILTER DATA PUTUSAN =====");
        System.out.println("Kosongkan input jika kriteria tidak digunakan.");

        System.out.print("Jenis narkotika: ");
        String jenis = input.nextLine().trim();

        System.out.print("Berat minimum (gram): ");
        String beratMinInput = input.nextLine().trim();

        System.out.print("Berat maksimum (gram): ");
        String beratMaxInput = input.nextLine().trim();

        System.out.print("Pasal terbukti: ");
        String pasal = input.nextLine().trim();

        System.out.print("Vonis minimum (bulan): ");
        String vonisMinInput = input.nextLine().trim();

        System.out.print("Vonis maksimum (bulan): ");
        String vonisMaxInput = input.nextLine().trim();

        double beratMin = 0;
        double beratMax = Double.MAX_VALUE;
        int vonisMin = 0;
        int vonisMax = Integer.MAX_VALUE;

        try {
            if (!beratMinInput.isEmpty()) {
                beratMin = Double.parseDouble(
                        beratMinInput.replace(',', '.')
                );
            }

            if (!beratMaxInput.isEmpty()) {
                beratMax = Double.parseDouble(
                        beratMaxInput.replace(',', '.')
                );
            }

            if (!vonisMinInput.isEmpty()) {
                vonisMin = Integer.parseInt(vonisMinInput);
            }

            if (!vonisMaxInput.isEmpty()) {
                vonisMax = Integer.parseInt(vonisMaxInput);
            }

            if (!Double.isFinite(beratMin) ||
                    !Double.isFinite(beratMax)) {
                System.out.println("Berat harus berupa angka yang valid.");
                return;
            }

            if (beratMin < 0 || beratMax < 0 ||
                    vonisMin < 0 || vonisMax < 0) {
                System.out.println("Nilai filter tidak boleh negatif.");
                return;
            }

            if (beratMin > beratMax || vonisMin > vonisMax) {
                System.out.println("Rentang minimum tidak boleh melebihi maksimum.");
                return;
            }

        } catch (NumberFormatException e) {
            System.out.println("Input angka tidak valid.");
            return;
        }

        int jumlah = 0;

        System.out.println("\n===== HASIL FILTER PUTUSAN =====");

        for (int i = 0; i < dataPutusan.size(); i++) {
            Putusan p = dataPutusan.get(i);
            boolean cocok = true;

            if (!jenis.isEmpty()) {
                cocok = p.getJenisNarkotika() != null &&
                        p.getJenisNarkotika().toLowerCase()
                                .contains(jenis.toLowerCase());
            }

            if (cocok && !beratMinInput.isEmpty()) {
                cocok = p.getBeratBarangBuktiGram() >= beratMin;
            }

            if (cocok && !beratMaxInput.isEmpty()) {
                cocok = p.getBeratBarangBuktiGram() <= beratMax;
            }

            if (cocok && !pasal.isEmpty()) {
                cocok = p.getPasalTerbukti() != null &&
                        p.getPasalTerbukti().toLowerCase()
                                .contains(pasal.toLowerCase());
            }

            if (cocok && !vonisMinInput.isEmpty()) {
                cocok = p.getVonisBulan() >= vonisMin;
            }

            if (cocok && !vonisMaxInput.isEmpty()) {
                cocok = p.getVonisBulan() <= vonisMax;
            }

            if (cocok) {
                jumlah++;
                System.out.println("\nData ke-" + jumlah);
                System.out.println(p);
            }
        }

        System.out.println("\nJumlah data sesuai filter: " + jumlah);
        System.out.println(
                "Invariant struktur utama: " +
                dataPutusan.validateInvariant()
        );

        audit.catatAktivitas(
                "FILTER",
                "Melakukan filter gabungan. Jumlah hasil: " + jumlah
        );
    }
    // Memproses data menggunakan Queue FIFO
    private void prosesAntrean() {
        System.out.println("\n===== PROSES ANTREAN PUTUSAN =====");

        if (dataPutusan.isEmpty()) {
            System.out.println("Tidak ada data untuk diproses.");
            return;
        }

        QueueUtama<Putusan> antrean = new QueueUtama<>();

        for (int i = 0; i < dataPutusan.size(); i++) {
            antrean.enqueue(dataPutusan.get(i));
        }

        System.out.println("Jumlah antrean: " + antrean.size());

        while (!antrean.isEmpty()) {
            Putusan p = antrean.dequeue();

            System.out.println("\nMemproses Case ID: " + p.getCaseId());
            System.out.println("Nomor perkara: " + p.getNomorPerkara());
        }

        System.out.println("\nSeluruh antrean berhasil diproses.");
        System.out.println("Data utama tetap tersimpan.");

        audit.catatAktivitas(
                "QUEUE",
                "Memproses antrean " + dataPutusan.size() + " putusan"
        );
    }

    // Menampilkan riwayat Audit
    private void tampilkanAudit() {
        System.out.println("\n===== RIWAYAT AKTIVITAS =====");

        audit.tampilkanSemuaRiwayat();

        System.out.println(
                "Total aktivitas: " + audit.getJumlahAktivitas()
        );
    }

    // Membaca input angka dengan aman
    private int bacaAngka() {
        while (!input.hasNextInt()) {
            System.out.println("Masukkan harus berupa angka!");
            input.nextLine();
            System.out.print("Masukkan pilihan: ");
        }

        int angka = input.nextInt();
        input.nextLine();

        return angka;
    }

    private double bacaBerat() {
        while (true) {
            try {
                System.out.print("Berat barang bukti (gram): ");
                double nilai = Double.parseDouble(
                        input.nextLine().trim().replace(',', '.')
                );

                if (Double.isFinite(nilai) && nilai >= 0) {
                    return nilai;
                }

                System.out.println("Berat tidak boleh negatif.");

            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang valid.");
            }
        }
    }

    private int bacaBulan(String keterangan) {
        while (true) {
            try {
                System.out.print(keterangan);
                int nilai = Integer.parseInt(input.nextLine().trim());

                if (nilai >= 0) {
                    return nilai;
                }

                System.out.println("Nilai tidak boleh negatif.");

            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang valid.");
            }
        }
    }

    private long bacaDenda() {
        while (true) {
            try {
                System.out.print("Denda (rupiah): ");
                long nilai = Long.parseLong(input.nextLine().trim());

                if (nilai >= 0) {
                    return nilai;
                }

                System.out.println("Denda tidak boleh negatif.");

            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang valid.");
            }
        }
    }

    private String bacaWajib(String keterangan) {
        while (true) {
            System.out.print(keterangan);
            String nilai = input.nextLine().trim();

            if (!nilai.isEmpty()) {
                return nilai;
            }

            System.out.println("Kolom wajib diisi.");
        }
    }

    private LocalDate bacaTanggal() {
        while (true) {
            System.out.print(
                    "Tanggal putusan (yyyy-MM-dd, kosong jika tidak ada): "
            );

            String tanggal = input.nextLine().trim();

            if (tanggal.isEmpty()) {
                return null;
            }

            try {
                return LocalDate.parse(tanggal);
            } catch (DateTimeParseException e) {
                System.out.println("Format tanggal tidak valid.");
            }
        }
    }

    // Input data putusan melalui menu
    private void inputPutusan() {
        System.out.println("\n===== TAMBAH DATA PUTUSAN =====");

        String caseId = bacaWajib("Case ID: ");

        if (cariIndeks(caseId) != -1) {
            System.out.println("Case ID sudah digunakan.");
            return;
        }

        String nomorPerkara = bacaWajib("Nomor perkara: ");
        String pengadilan = bacaWajib("Pengadilan: ");
        LocalDate tanggalPutusan = bacaTanggal();
        String terdakwaKode = bacaWajib("Kode terdakwa: ");
        String jenisNarkotika = bacaWajib("Jenis narkotika: ");

        double berat = bacaBerat();

        System.out.print("Pasal dakwaan: ");
        String pasalDakwaan = input.nextLine();

        System.out.print("Pasal terbukti: ");
        String pasalTerbukti = input.nextLine();

        int tuntutan = bacaBulan("Tuntutan (bulan): ");
        int vonis = bacaBulan("Vonis (bulan): ");
        long denda = bacaDenda();

        System.out.print("Barang bukti: ");
        String barangBukti = input.nextLine();

        System.out.print("Keadaan memberatkan: ");
        String memberatkan = input.nextLine();

        System.out.print("Keadaan meringankan: ");
        String meringankan = input.nextLine();

        System.out.print("Source pages: ");
        String sourcePages = input.nextLine();

        Putusan putusan = new Putusan(
                caseId,
                nomorPerkara,
                pengadilan,
                tanggalPutusan,
                terdakwaKode,
                jenisNarkotika,
                berat,
                pasalDakwaan,
                pasalTerbukti,
                tuntutan,
                vonis,
                denda,
                barangBukti,
                memberatkan,
                meringankan,
                sourcePages
        );

        tambahPutusan(putusan);
    }


    // Menu pengurutan vonis menggunakan Merge Sort
    private void urutkanPutusan() {
        if (dataPutusan.isEmpty()) {
            System.out.println("Belum ada data putusan.");
            return;
        }

        System.out.println("\n===== PENGURUTAN VONIS =====");
        System.out.println("1. Ascending (terendah ke tertinggi)");
        System.out.println("2. Descending (tertinggi ke terendah)");
        System.out.print("Pilih urutan: ");

        int pilihan = bacaAngka();

        if (pilihan != 1 && pilihan != 2) {
            System.out.println("Pilihan tidak tersedia.");
            return;
        }

        List<Putusan> daftar = new ArrayList<>();

        for (int i = 0; i < dataPutusan.size(); i++) {
            daftar.add(dataPutusan.get(i));
        }

        mergeSortVonis(daftar, 0, daftar.size() - 1, pilihan == 1);

        System.out.println("\n===== HASIL PENGURUTAN VONIS =====");

        for (int i = 0; i < daftar.size(); i++) {
            Putusan p = daftar.get(i);

            System.out.println(
                    (i + 1) + ". Case ID: " + p.getCaseId()
                    + " | Vonis: " + p.getVonisBulan() + " bulan"
                    + " | Nomor perkara: " + p.getNomorPerkara()
            );
        }

        System.out.println("Total data diurutkan: " + daftar.size());
        System.out.println(
                "Invariant Linked List: " +
                dataPutusan.validateInvariant()
        );

        audit.catatAktivitas(
                "PENGURUTAN",
                "Mengurutkan " + daftar.size() +
                " data berdasarkan vonis secara " +
                (pilihan == 1 ? "ascending" : "descending")
        );
    }

    // Proses utama Merge Sort
    private void mergeSortVonis(
            List<Putusan> daftar,
            int kiri,
            int kanan,
            boolean ascending
    ) {
        if (kiri >= kanan) {
            return;
        }

        int tengah = kiri + (kanan - kiri) / 2;

        mergeSortVonis(daftar, kiri, tengah, ascending);
        mergeSortVonis(daftar, tengah + 1, kanan, ascending);

        gabungkanVonis(daftar, kiri, tengah, kanan, ascending);
    }

    // Menggabungkan dua bagian yang sudah terurut
    private void gabungkanVonis(
            List<Putusan> daftar,
            int kiri,
            int tengah,
            int kanan,
            boolean ascending
    ) {
        List<Putusan> sementara = new ArrayList<>();

        int i = kiri;
        int j = tengah + 1;

        while (i <= tengah && j <= kanan) {
            int vonisKiri = daftar.get(i).getVonisBulan();
            int vonisKanan = daftar.get(j).getVonisBulan();

            boolean ambilKiri = ascending
                    ? vonisKiri <= vonisKanan
                    : vonisKiri >= vonisKanan;

            if (ambilKiri) {
                sementara.add(daftar.get(i));
                i++;
            } else {
                sementara.add(daftar.get(j));
                j++;
            }
        }

        while (i <= tengah) {
            sementara.add(daftar.get(i));
            i++;
        }

        while (j <= kanan) {
            sementara.add(daftar.get(j));
            j++;
        }

        for (int k = 0; k < sementara.size(); k++) {
            daftar.set(kiri + k, sementara.get(k));
        }
    }
    // Menampilkan hasil agregasi statistik putusan
    private void tampilkanStatistik() {
        if (dataPutusan.isEmpty()) {
            System.out.println("Belum ada data putusan.");
            return;
        }

        int jumlah = dataPutusan.size();
        int totalVonis = 0;
        int vonisTerendah = Integer.MAX_VALUE;
        int vonisTertinggi = Integer.MIN_VALUE;

        double totalBerat = 0;
        long totalDenda = 0;

        Map<String, Integer> jumlahPerJenis = new LinkedHashMap<>();

        for (int i = 0; i < jumlah; i++) {
            Putusan p = dataPutusan.get(i);

            int vonis = p.getVonisBulan();
            double berat = p.getBeratBarangBuktiGram();
            long denda = p.getDendaRupiah();

            totalVonis += vonis;
            totalBerat += berat;
            totalDenda += denda;

            if (vonis < vonisTerendah) {
                vonisTerendah = vonis;
            }

            if (vonis > vonisTertinggi) {
                vonisTertinggi = vonis;
            }

            String jenis = p.getJenisNarkotika();

            if (jenis == null || jenis.trim().isEmpty()) {
                jenis = "Tidak diketahui";
            }

            jumlahPerJenis.put(
                    jenis,
                    jumlahPerJenis.getOrDefault(jenis, 0) + 1
            );
        }

        System.out.println("\n===== STATISTIK DATA PUTUSAN =====");

        System.out.println("Total jumlah putusan : " + jumlah);

        System.out.printf(
                "Rata-rata vonis      : %.2f bulan%n",
                (double) totalVonis / jumlah
        );

        System.out.println("Vonis terendah       : " + vonisTerendah + " bulan");
        System.out.println("Vonis tertinggi      : " + vonisTertinggi + " bulan");

        System.out.printf(
                "Total berat bukti    : %.2f gram%n",
                totalBerat
        );

        System.out.printf(
                "Rata-rata berat bukti: %.2f gram%n",
                totalBerat / jumlah
        );

        System.out.println("Total denda          : Rp " + totalDenda);

        System.out.println("\nJumlah berdasarkan jenis narkotika:");

        for (Map.Entry<String, Integer> entry : jumlahPerJenis.entrySet()) {
            System.out.println(
                    "- " + entry.getKey() + ": " + entry.getValue() + " putusan"
            );
        }

        boolean invariantValid = dataPutusan.validateInvariant();

        System.out.println("\nInvariant Linked List: " + invariantValid);

        audit.catatAktivitas(
                "STATISTIK",
                "Menampilkan agregasi statistik dari " + jumlah + " putusan"
        );
    }
    // Menu Graph, BFS, DFS, dan Minimum Spanning Forest
    private void menuGraphMST() {
        GraphPutusan graph = new GraphPutusan();
        graph.buildFromData(dataPutusan, 2);

        if (graph.jumlahVertex() == 0) {
            System.out.println("Belum ada data putusan.");
            return;
        }

        int pilihan;

        do {
            System.out.println("\n===== MENU GRAPH DAN MST =====");
            System.out.println("Jumlah vertex: " + graph.jumlahVertex());
            System.out.println("Jumlah edge  : " + graph.jumlahEdge());
            System.out.println("1. Tampilkan Graph");
            System.out.println("2. Breadth First Search (BFS)");
            System.out.println("3. Depth First Search (DFS)");
            System.out.println("4. Minimum Spanning Tree (Kruskal)");
            System.out.println("0. Kembali");
            System.out.print("Pilih menu: ");

            pilihan = bacaAngka();

            switch (pilihan) {
                case 1:
                    graph.tampilkanGraph();
                    break;

                case 2:
                case 3:
                    Map<String, List<String>> adjacency =
                            graph.getAdjacencyList();

                    String idAwal = null;

                    for (Map.Entry<String, List<String>> entry :
                            adjacency.entrySet()) {
                        if (!entry.getValue().isEmpty()) {
                            idAwal = entry.getKey();
                            break;
                        }
                    }

                    if (idAwal == null) {
                        idAwal = adjacency.keySet().iterator().next();
                    }

                    System.out.println("Vertex tersedia. Contoh: " + idAwal);
                    System.out.print("Masukkan Case ID awal (kosong untuk default): ");
                    String inputId = input.nextLine().trim();

                    if (!inputId.isEmpty()) {
                        idAwal = inputId;
                    }

                    if (!graph.containsVertex(idAwal)) {
                        System.out.println("Case ID tidak ditemukan dalam Graph.");
                        break;
                    }

                    if (pilihan == 2) {
                        System.out.println("\n===== HASIL BFS =====");
                        System.out.println(graph.bfs(idAwal));
                    } else {
                        System.out.println("\n===== HASIL DFS =====");
                        System.out.println(graph.dfs(idAwal));
                    }
                    break;

                case 4:
                    KruskalMST kruskal = new KruskalMST();
                    KruskalMST.HasilMST hasil = kruskal.cariMST(graph);

                    System.out.println("\n===== HASIL KRUSKAL MST/MSF =====");
                    kruskal.tampilkanHasil(hasil);

                    audit.catatAktivitas(
                            "MST",
                            "Menghitung Kruskal pada " +
                            graph.jumlahVertex() + " vertex"
                    );
                    break;

                case 0:
                    System.out.println("Kembali ke menu utama.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 0);
    }


    // Pencarian menggunakan Composite Index
    private void cariDenganCompositeIndex() {
        System.out.println("\n===== PENCARIAN COMPOSITE INDEX =====");

        System.out.print("Masukkan jenis narkotika: ");
        String jenis = input.nextLine().trim();

        System.out.print("Masukkan nama pengadilan: ");
        String pengadilan = input.nextLine().trim();

        if (jenis.isEmpty() || pengadilan.isEmpty()) {
            System.out.println("Input tidak boleh kosong.");
            return;
        }

        List<Putusan> hasil = compositeIndex.cari(jenis, pengadilan);

        if (hasil.isEmpty()) {
            System.out.println("Tidak ditemukan putusan dengan kombinasi tersebut.");
        } else {
            System.out.println("\nHasil pencarian:");

            for (int i = 0; i < hasil.size(); i++) {
                System.out.println("\nData ke-" + (i + 1));
                System.out.println(hasil.get(i));
            }
        }

        System.out.println("\nJumlah hasil: " + hasil.size());

        audit.catatAktivitas(
                "CARI COMPOSITE INDEX",
                "Jenis narkotika: " + jenis
                        + ", Pengadilan: " + pengadilan
                        + ", Hasil: " + hasil.size()
        );
    }


    // Mengubah daftar Putusan menjadi daftar Case ID
    private List<String> daftarCaseId(List<Putusan> daftar) {
        List<String> hasil = new ArrayList<>();

        for (Putusan p : daftar) {
            hasil.add(p.getCaseId());
        }

        return hasil;
    }

    // Menu Binary Tree, BST, dan AVL
    private void menuTree() {
        int pilihan;

        do {
            // Indeks dibangun ulang dari data utama agar selalu terbaru
            BSTPutusan bst = new BSTPutusan();
            AVLPutusan avl = new AVLPutusan();

            for (int i = 0; i < dataPutusan.size(); i++) {
                bst.insert(dataPutusan.get(i));
                avl.insert(dataPutusan.get(i));
            }

            System.out.println("\n===== MENU BINARY TREE, BST, DAN AVL =====");
            System.out.println("Jumlah data: " + dataPutusan.size());
            System.out.println("1. Traversal Binary Tree");
            System.out.println("2. Traversal BST");
            System.out.println("3. Traversal AVL");
            System.out.println("4. Cari data dengan BST");
            System.out.println("5. Cari data dengan AVL");
            System.out.println("6. Statistik tinggi dan keseimbangan");
            System.out.println("7. Tambah data putusan");
            System.out.println("8. Hapus data putusan");
            System.out.println("0. Kembali");
            System.out.print("Pilih menu: ");

            pilihan = bacaAngka();

            switch (pilihan) {
                case 1:
                    if (dataPutusan.isEmpty()) {
                        System.out.println("Belum ada data.");
                        break;
                    }

                    BinaryTree<Putusan> binaryTree = new BinaryTree<>();
                    binaryTree.setRoot(dataPutusan.get(0));

                    if (dataPutusan.size() > 1) {
                        binaryTree.setLeft(
                                binaryTree.getRoot(),
                                dataPutusan.get(1)
                        );
                    }

                    if (dataPutusan.size() > 2) {
                        binaryTree.setRight(
                                binaryTree.getRoot(),
                                dataPutusan.get(2)
                        );
                    }

                    System.out.println("\n=== TRAVERSAL BINARY TREE ===");
                    System.out.println("Preorder  : " +
                            daftarCaseId(binaryTree.preorder()));
                    System.out.println("Inorder   : " +
                            daftarCaseId(binaryTree.inorder()));
                    System.out.println("Postorder : " +
                            daftarCaseId(binaryTree.postorder()));
                    System.out.println("Tinggi    : " + binaryTree.height());
                    break;

                case 2:
                    System.out.println("\n=== TRAVERSAL BST ===");
                    System.out.println("Preorder  : " + daftarCaseId(bst.preorder()));
                    System.out.println("Inorder   : " + daftarCaseId(bst.inorder()));
                    System.out.println("Postorder : " + daftarCaseId(bst.postorder()));
                    System.out.println("LevelOrder: " + daftarCaseId(bst.levelOrder()));
                    System.out.println("Tinggi BST: " + bst.height());
                    break;

                case 3:
                    System.out.println("\n=== TRAVERSAL AVL ===");
                    System.out.println("Preorder  : " + daftarCaseId(avl.preorder()));
                    System.out.println("Inorder   : " + daftarCaseId(avl.inorder()));
                    System.out.println("Postorder : " + daftarCaseId(avl.postorder()));
                    System.out.println("LevelOrder: " + daftarCaseId(avl.levelOrder()));
                    System.out.println("Tinggi AVL: " + avl.height());
                    System.out.println("Balance Factor akar: " +
                            avl.getBalanceFactor());
                    System.out.println("Jumlah rotasi: " + avl.getRotationCount());
                    break;

                case 4:
                case 5:
                    System.out.print("Masukkan Case ID yang dicari: ");
                    String idCari = input.nextLine().trim();

                    Putusan ditemukan;
                    int perbandingan;

                    if (pilihan == 4) {
                        ditemukan = bst.search(idCari);
                        perbandingan = bst.getComparisonCount();
                        System.out.println("\n=== PENCARIAN BST ===");
                    } else {
                        ditemukan = avl.search(idCari);
                        perbandingan = avl.getComparisonCount();
                        System.out.println("\n=== PENCARIAN AVL ===");
                    }

                    if (ditemukan != null) {
                        System.out.println("Data ditemukan:");
                        System.out.println(ditemukan);
                    } else {
                        System.out.println("Data tidak ditemukan.");
                    }

                    System.out.println("Jumlah perbandingan: " + perbandingan);
                    break;

                case 6:
                    System.out.println("\n=== PERBANDINGAN BST DAN AVL ===");
                    System.out.println("Jumlah data : " + dataPutusan.size());
                    System.out.println("Tinggi BST  : " + bst.height());
                    System.out.println("Tinggi AVL  : " + avl.height());
                    System.out.println("Rotasi AVL  : " + avl.getRotationCount());

                    if (!dataPutusan.isEmpty()) {
                        String idUji = dataPutusan.get(
                                dataPutusan.size() - 1
                        ).getCaseId();

                        bst.search(idUji);
                        int bandingBST = bst.getComparisonCount();

                        avl.search(idUji);
                        int bandingAVL = avl.getComparisonCount();

                        System.out.println("Case ID uji : " + idUji);
                        System.out.println("Perbandingan BST: " + bandingBST);
                        System.out.println("Perbandingan AVL: " + bandingAVL);
                    }
                    break;

                case 7:
                    inputPutusan();
                    break;

                case 8:
                    hapusPutusan();
                    break;

                case 0:
                    System.out.println("Kembali ke menu utama.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 0);
    }
    // Menu Composite Index berdasarkan jenis narkotika dan pengadilan
    private void menuCompositeIndex() {
        CompositeIndexPutusan indeks = new CompositeIndexPutusan();
        indeks.bangunIndeks(dataPutusan);

        System.out.println("\n=== COMPOSITE INDEX PUTUSAN ===");
        System.out.println("Jumlah kombinasi indeks: " + indeks.jumlahKombinasi());

        System.out.print("Masukkan jenis narkotika: ");
        String jenis = input.nextLine().trim();

        System.out.print("Masukkan nama pengadilan: ");
        String pengadilan = input.nextLine().trim();

        List<Putusan> hasil = indeks.cari(jenis, pengadilan);

        System.out.println("\n=== HASIL PENCARIAN COMPOSITE INDEX ===");
        System.out.println("Jenis narkotika: " + jenis);
        System.out.println("Pengadilan: " + pengadilan);
        System.out.println("Jumlah ditemukan: " + hasil.size());

        for (Putusan p : hasil) {
            System.out.println(p);
        }
    }
    // Menu utama
    private void jalankan() {
        int pilihan;

        do {
            System.out.println("\n======================================");
            System.out.println(" SISTEM PENGELOLAAN PUTUSAN NARKOTIKA");
            System.out.println("======================================");
            System.out.println("1. Tambah data putusan");
            System.out.println("2. Tampilkan seluruh data putusan");
            System.out.println("3. Jumlah data putusan");
            System.out.println("4. Cari putusan");
            System.out.println("5. Hapus data putusan");
            System.out.println("6. Filter data putusan");
            System.out.println("7. Proses antrean Queue");
            System.out.println("8. Riwayat aktivitas Audit");
            System.out.println("9. Keluar");
            System.out.println("10. Ekspor data dan laporan");
            System.out.println("11. Pengurutan vonis");
            System.out.println("12. Agregasi statistik");
            System.out.println("13. Graph, BFS, DFS, dan MST");
            System.out.println("14. Binary Tree, BST, dan AVL");
            System.out.println("15. Composite Index Putusan");
            System.out.println("======================================");
            System.out.print("Pilih menu: ");

            pilihan = bacaAngka();

            switch (pilihan) {
                case 1:
                    inputPutusan();
                    break;
                case 2:
                    tampilkanPutusan();
                    break;
                case 3:
                    System.out.println("Jumlah data putusan: " + jumlahPutusan());
                    System.out.println("Invariant valid: " + dataPutusan.validateInvariant());
                    break;
                case 4:
                    cariPutusan();
                    break;
                case 5:
                    hapusPutusan();
                    break;
                case 6:
                    filterPutusan();
                    break;
                case 7:
                    prosesAntrean();
                    break;
                case 8:
                    tampilkanAudit();
                    break;
                case 9:
                    simpanDataKeCSV();
                    System.out.println("Terima kasih. Program selesai.");
                    break;
                case 10:
                    menuEkspor();
                    break;
                case 11:
                    urutkanPutusan();
                    break;
                case 12:
                    tampilkanStatistik();
                    break;
                case 13:
                    menuGraphMST();
                    break;
                case 14:
                    menuTree();
                    break;
                case 15:
                    cariDenganCompositeIndex();
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 9);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        PutusanManager manager = new PutusanManager(input);
        manager.jalankan();

        input.close();
    }
}

