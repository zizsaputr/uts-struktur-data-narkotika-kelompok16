
package strukturdata;

import model.Putusan;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Composite Index berdasarkan kombinasi jenis narkotika
 * dan nama pengadilan.
 */
public class CompositeIndexPutusan {

    private final Map<String, List<Putusan>> index;

    public CompositeIndexPutusan() {
        this.index = new LinkedHashMap<>();
    }

    private String buatKunci(String jenisNarkotika, String pengadilan) {
        if (jenisNarkotika == null || pengadilan == null) {
            return null;
        }

        String jenis = jenisNarkotika.trim().toLowerCase();
        String pengadilanNormal = pengadilan.trim().toLowerCase();

        if (jenis.isEmpty() || pengadilanNormal.isEmpty()) {
            return null;
        }

        return jenis + "|" + pengadilanNormal;
    }

    /**
     * Membangun ulang indeks dari struktur data utama.
     * Disediakan untuk kompatibilitas dengan menu Composite Index.
     */
    public void bangunIndeks(StrukturDataUtama<Putusan> data) {
        index.clear();

        if (data == null) {
            return;
        }

        for (int i = 0; i < data.size(); i++) {
            tambah(data.get(i));
        }
    }

    public boolean tambah(Putusan putusan) {
        if (putusan == null) {
            return false;
        }

        String kunci = buatKunci(
                putusan.getJenisNarkotika(),
                putusan.getPengadilan()
        );

        if (kunci == null) {
            return false;
        }

        List<Putusan> daftar = index.computeIfAbsent(
                kunci,
                key -> new ArrayList<>()
        );

        for (Putusan data : daftar) {
            if (data.getCaseId() != null
                    && putusan.getCaseId() != null
                    && data.getCaseId().equalsIgnoreCase(putusan.getCaseId())) {
                return false;
            }
        }

        daftar.add(putusan);
        return true;
    }

    public List<Putusan> cari(String jenisNarkotika, String pengadilan) {
        String kunci = buatKunci(jenisNarkotika, pengadilan);

        if (kunci == null) {
            return new ArrayList<>();
        }

        List<Putusan> hasil = index.get(kunci);

        return hasil == null
                ? new ArrayList<>()
                : new ArrayList<>(hasil);
    }

    public boolean hapus(Putusan putusan) {
        if (putusan == null) {
            return false;
        }

        String kunci = buatKunci(
                putusan.getJenisNarkotika(),
                putusan.getPengadilan()
        );

        if (kunci == null) {
            return false;
        }

        List<Putusan> daftar = index.get(kunci);

        if (daftar == null) {
            return false;
        }

        boolean dihapus = daftar.removeIf(data ->
                data.getCaseId() != null
                        && putusan.getCaseId() != null
                        && data.getCaseId().equalsIgnoreCase(putusan.getCaseId())
        );

        if (daftar.isEmpty()) {
            index.remove(kunci);
        }

        return dihapus;
    }

    public int jumlahKunci() {
        return index.size();
    }

    public int jumlahKombinasi() {
        return jumlahKunci();
    }

    public int jumlahData() {
        int jumlah = 0;

        for (List<Putusan> daftar : index.values()) {
            jumlah += daftar.size();
        }

        return jumlah;
    }

    public void clear() {
        index.clear();
    }

    public boolean validateInvariant() {
        for (Map.Entry<String, List<Putusan>> entry : index.entrySet()) {
            if (entry.getKey() == null
                    || entry.getValue() == null
                    || entry.getValue().isEmpty()) {
                return false;
            }

            for (Putusan putusan : entry.getValue()) {
                if (putusan == null) {
                    return false;
                }

                String kunci = buatKunci(
                        putusan.getJenisNarkotika(),
                        putusan.getPengadilan()
                );

                if (!entry.getKey().equals(kunci)) {
                    return false;
                }
            }
        }

        return true;
    }
}
