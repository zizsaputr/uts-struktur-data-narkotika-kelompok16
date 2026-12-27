package strukturdata;

public class StrukturDataUtamaTest {

    public static void main(String[] args) {

        StrukturDataUtama<String> data = new StrukturDataUtama<>();

        System.out.println("=== PENGUJIAN LINKED LIST UTAMA ===");

        // 1. Pengujian kondisi awal
        System.out.println("1. KONDISI AWAL");
        System.out.println("Kosong: " + data.isEmpty());
        System.out.println("Jumlah data: " + data.size());
        System.out.println("Valid: " + data.validateInvariant());

        // 2. Pengujian tambah data
        System.out.println("\n2. TAMBAH DATA");
        data.add("K-001");
        data.add("K-002");
        data.add("K-003");

        System.out.println("Jumlah data: " + data.size());
        System.out.println("Data indeks 0: " + data.get(0));
        System.out.println("Data indeks 2: " + data.get(2));
        System.out.println("Valid: " + data.validateInvariant());

        // 3. Pengujian pencarian
        System.out.println("\n3. PENCARIAN DATA");
        System.out.println("Indeks K-002: " + data.indexOf("K-002"));
        System.out.println("Indeks K-999: " + data.indexOf("K-999"));

        // 4. Pengujian hapus data tengah
        System.out.println("\n4. HAPUS DATA TENGAH");
        System.out.println("Data dihapus: " + data.remove(1));
        System.out.println("Jumlah data: " + data.size());
        System.out.println("Valid: " + data.validateInvariant());

        // 5. Pengujian hapus data pertama
        System.out.println("\n5. HAPUS DATA PERTAMA");
        System.out.println("Data dihapus: " + data.remove(0));
        System.out.println("Data tersisa: " + data.get(0));
        System.out.println("Valid: " + data.validateInvariant());

        // 6. Pengujian hapus data terakhir
        System.out.println("\n6. HAPUS DATA TERAKHIR");
        System.out.println("Data dihapus: " + data.remove(0));
        System.out.println("Kosong: " + data.isEmpty());
        System.out.println("Jumlah data: " + data.size());
        System.out.println("Valid: " + data.validateInvariant());

        // 7. Pengujian clear
        System.out.println("\n7. PENGUJIAN CLEAR");
        data.add("K-010");
        data.add("K-011");
        data.clear();

        System.out.println("Jumlah setelah clear: " + data.size());
        System.out.println("Kosong: " + data.isEmpty());
        System.out.println("Valid: " + data.validateInvariant());

        System.out.println("\n=== PENGUJIAN SELESAI ===");
    }
}