package strukturdata.graph;

import model.Putusan;
import strukturdata.CSVImporter;
import strukturdata.StrukturDataUtama;

public class GraphIntegrationTest {

    public static void main(String[] args) {

        StrukturDataUtama<Putusan> data = new StrukturDataUtama<>();
        CSVImporter importer = new CSVImporter();

        try {
            CSVImporter.ImportResult hasil =
                    importer.importCSV("data/putusan-50.csv", data);

            System.out.println("=== HASIL IMPORT DATA ===");
            System.out.println("Berhasil : " + hasil.getBerhasil());
            System.out.println("Gagal    : " + hasil.getGagal());

            GraphPutusan graph = new GraphPutusan();

            // Maksimal dua tetangga terdekat setiap vertex.
            graph.buildFromData(data, 2);

            System.out.println("\n=== INFORMASI GRAPH ===");
            System.out.println("Jumlah vertex : " + graph.jumlahVertex());
            System.out.println("Jumlah edge   : " + graph.jumlahEdge());

            System.out.println("\n=== REPRESENTASI GRAPH ===");
            graph.tampilkanGraph();

            if (graph.jumlahVertex() > 0) {
                String idAwal = null;

                for (String id : graph.getAdjacencyList().keySet()) {
                    if (!graph.getAdjacencyList().get(id).isEmpty()) {
                        idAwal = id;
                        break;
                    }
                }

                System.out.println("\n=== BREADTH FIRST SEARCH ===");
                System.out.println("Mulai dari " + idAwal);
                System.out.println("Hasil BFS: " + graph.bfs(idAwal));

                System.out.println("\n=== DEPTH FIRST SEARCH ===");
                System.out.println("Mulai dari " + idAwal);
                System.out.println("Hasil DFS: " + graph.dfs(idAwal));
            }

            System.out.println("\n=== MINIMUM SPANNING FOREST ===");
            KruskalMST kruskal = new KruskalMST();
            KruskalMST.HasilMST hasilMST = kruskal.cariMST(graph);
            kruskal.tampilkanHasil(hasilMST);

            System.out.println("\n=== PENGUJIAN SELESAI ===");

        } catch (Exception e) {
            System.out.println("Pengujian gagal: " + e.getMessage());
            e.printStackTrace();
        }
    }
}