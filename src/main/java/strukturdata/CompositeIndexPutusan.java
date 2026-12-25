package strukturdata;

import model.Putusan;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CompositeIndexPutusan {

    private final Map<String, List<Putusan>> indeks = new LinkedHashMap<>();

    private String buatKunci(String jenis, String pengadilan) {
        return jenis.trim().toLowerCase() + "|" +
               pengadilan.trim().toLowerCase();
    }

    public void bangunIndeks(StrukturDataUtama<Putusan> data) {
        indeks.clear();

        for (int i = 0; i < data.size(); i++) {
            Putusan p = data.get(i);

            String kunci = buatKunci(
                p.getJenisNarkotika(),
                p.getPengadilan()
            );

            indeks.computeIfAbsent(kunci, k -> new ArrayList<>()).add(p);
        }
    }

    public List<Putusan> cari(String jenis, String pengadilan) {
        if (jenis == null || pengadilan == null) {
            return new ArrayList<>();
        }

        String kunci = buatKunci(jenis, pengadilan);
        List<Putusan> hasil = indeks.get(kunci);

        return hasil == null ? new ArrayList<>() : new ArrayList<>(hasil);
    }

    public int jumlahKombinasi() {
        return indeks.size();
    }
}