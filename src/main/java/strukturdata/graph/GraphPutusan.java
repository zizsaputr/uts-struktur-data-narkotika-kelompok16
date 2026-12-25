package strukturdata.graph;

import model.Putusan;
import strukturdata.StrukturDataUtama;
import java.util.*;

public class GraphPutusan {

    public static class Edge {
        private final String asal;
        private final String tujuan;
        private final double bobot;

        public Edge(String asal, String tujuan, double bobot) {
            this.asal = asal;
            this.tujuan = tujuan;
            this.bobot = bobot;
        }

        public String getAsal() { return asal; }
        public String getTujuan() { return tujuan; }
        public double getBobot() { return bobot; }
    }

    private final Map<String, List<Edge>> adjacencyList =
            new LinkedHashMap<>();

    public void addVertex(String id) {
        if (id != null && !id.trim().isEmpty()) {
            adjacencyList.putIfAbsent(id, new ArrayList<>());
        }
    }

    public void addEdge(String id1, String id2, double bobot) {
        if (id1 == null || id2 == null || id1.equals(id2)
                || !Double.isFinite(bobot) || bobot < 0) {
            return;
        }

        addVertex(id1);
        addVertex(id2);

        if (cariEdge(id1, id2) != null) {
            return;
        }

        adjacencyList.get(id1).add(new Edge(id1, id2, bobot));
        adjacencyList.get(id2).add(new Edge(id2, id1, bobot));
    }

    private Edge cariEdge(String asal, String tujuan) {
        if (!adjacencyList.containsKey(asal)) return null;

        for (Edge edge : adjacencyList.get(asal)) {
            if (edge.getTujuan().equals(tujuan)) {
                return edge;
            }
        }
        return null;
    }

    public void removeEdge(String id1, String id2) {
        if (adjacencyList.containsKey(id1)) {
            adjacencyList.get(id1).removeIf(
                    edge -> edge.getTujuan().equals(id2));
        }

        if (adjacencyList.containsKey(id2)) {
            adjacencyList.get(id2).removeIf(
                    edge -> edge.getTujuan().equals(id1));
        }
    }

    public void removeVertex(String id) {
        if (!adjacencyList.containsKey(id)) return;

        for (List<Edge> edges : adjacencyList.values()) {
            edges.removeIf(edge -> edge.getTujuan().equals(id));
        }

        adjacencyList.remove(id);
    }

    public boolean containsVertex(String id) {
        return adjacencyList.containsKey(id);
    }

    // Membentuk Graph dari data putusan.
    // Setiap vertex dihubungkan ke maksimal k tetangga terdekat
    // yang memiliki jenis narkotika sama dan berat valid.
    public void buildFromData(
            StrukturDataUtama<Putusan> data, int k) {

        adjacencyList.clear();

        if (data == null || k <= 0) return;

        for (int i = 0; i < data.size(); i++) {
            Putusan p = data.get(i);
            if (p != null) {
                addVertex(p.getCaseId());
            }
        }

        for (int i = 0; i < data.size(); i++) {
            Putusan asal = data.get(i);

            if (asal == null
                    || !Double.isFinite(asal.getBeratBarangBuktiGram())) {
                continue;
            }

            List<Edge> kandidat = new ArrayList<>();

            for (int j = 0; j < data.size(); j++) {
                if (i == j) continue;

                Putusan tujuan = data.get(j);

                if (tujuan == null
                        || !Double.isFinite(tujuan.getBeratBarangBuktiGram())) {
                    continue;
                }

                if (asal.getJenisNarkotika() == null
                        || !asal.getJenisNarkotika().equalsIgnoreCase(
                                tujuan.getJenisNarkotika())) {
                    continue;
                }

                double selisih = Math.abs(
                        asal.getBeratBarangBuktiGram()
                        - tujuan.getBeratBarangBuktiGram());

                kandidat.add(new Edge(
                        asal.getCaseId(),
                        tujuan.getCaseId(),
                        selisih));
            }

            kandidat.sort(Comparator.comparingDouble(Edge::getBobot));

            int batas = Math.min(k, kandidat.size());

            for (int j = 0; j < batas; j++) {
                Edge edge = kandidat.get(j);
                addEdge(edge.getAsal(), edge.getTujuan(), edge.getBobot());
            }
        }
    }

    public List<String> bfs(String mulai) {
        List<String> hasil = new ArrayList<>();

        if (!adjacencyList.containsKey(mulai)) return hasil;

        Set<String> dikunjungi = new LinkedHashSet<>();
        Queue<String> antrean = new LinkedList<>();

        dikunjungi.add(mulai);
        antrean.offer(mulai);

        while (!antrean.isEmpty()) {
            String sekarang = antrean.poll();
            hasil.add(sekarang);

            for (Edge edge : adjacencyList.get(sekarang)) {
                String tujuan = edge.getTujuan();

                if (dikunjungi.add(tujuan)) {
                    antrean.offer(tujuan);
                }
            }
        }

        return hasil;
    }

    public List<String> dfs(String mulai) {
        List<String> hasil = new ArrayList<>();

        if (!adjacencyList.containsKey(mulai)) return hasil;

        Set<String> dikunjungi = new LinkedHashSet<>();
        dfsRekursif(mulai, dikunjungi, hasil);

        return hasil;
    }

    private void dfsRekursif(
            String sekarang,
            Set<String> dikunjungi,
            List<String> hasil) {

        dikunjungi.add(sekarang);
        hasil.add(sekarang);

        for (Edge edge : adjacencyList.get(sekarang)) {
            String tujuan = edge.getTujuan();

            if (!dikunjungi.contains(tujuan)) {
                dfsRekursif(tujuan, dikunjungi, hasil);
            }
        }
    }

    public void tampilkanGraph() {
        for (String id : adjacencyList.keySet()) {
            System.out.print(id + " -> ");

            List<Edge> edges = adjacencyList.get(id);

            for (Edge edge : edges) {
                System.out.printf("%s (%.4f gram)  ",
                        edge.getTujuan(), edge.getBobot());
            }

            System.out.println();
        }
    }

    public int jumlahVertex() {
        return adjacencyList.size();
    }

    public int jumlahEdge() {
        int total = 0;

        for (List<Edge> edges : adjacencyList.values()) {
            total += edges.size();
        }

        return total / 2;
    }

    public List<Edge> getAllEdges() {
        List<Edge> hasil = new ArrayList<>();

        for (String asal : adjacencyList.keySet()) {
            for (Edge edge : adjacencyList.get(asal)) {
                if (asal.compareTo(edge.getTujuan()) < 0) {
                    hasil.add(new Edge(
                            asal, edge.getTujuan(), edge.getBobot()));
                }
            }
        }

        return hasil;
    }

    // Mempertahankan kompatibilitas dengan Graph lama.
    public Map<String, List<String>> getAdjacencyList() {
        Map<String, List<String>> hasil = new LinkedHashMap<>();

        for (String id : adjacencyList.keySet()) {
            List<String> tetangga = new ArrayList<>();

            for (Edge edge : adjacencyList.get(id)) {
                tetangga.add(edge.getTujuan());
            }

            hasil.put(id, tetangga);
        }

        return hasil;
    }

    public Map<String, List<Edge>> getWeightedAdjacencyList() {
        return adjacencyList;
    }
}