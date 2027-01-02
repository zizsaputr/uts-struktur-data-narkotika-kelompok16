
package strukturdata.graph;

import model.Putusan;
import strukturdata.CSVImporter;
import strukturdata.StrukturDataUtama;
import java.util.*;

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
            graph.buildFromData(data, 2);

            System.out.println("\n=== INFORMASI GRAPH DATASET ===");
            System.out.println("Jumlah vertex : " + graph.jumlahVertex());
            System.out.println("Jumlah edge   : " + graph.jumlahEdge());

            // Pengujian dari dua titik awal berbeda.
            List<String> titikAwal = new ArrayList<>();

            for (String id : graph.getAdjacencyList().keySet()) {
                if (!graph.getAdjacencyList().get(id).isEmpty()) {
                    titikAwal.add(id);
                }

                if (titikAwal.size() == 2) break;
            }

            for (String id : titikAwal) {
                System.out.println("\n=== PENELUSURAN DARI " + id + " ===");

                List<String> bfs = graph.bfs(id);
                List<String> dfs = graph.dfs(id);

                System.out.println("BFS: " + bfs);
                System.out.println("DFS: " + dfs);

                System.out.println("BFS tanpa duplikasi: "
                        + (bfs.size() == new HashSet<>(bfs).size()));

                System.out.println("DFS tanpa duplikasi: "
                        + (dfs.size() == new HashSet<>(dfs).size()));
            }

            // Pengujian Graph kecil dengan 7 vertex.
            System.out.println("\n=== PENGUJIAN GRAPH KECIL ===");

            GraphPutusan kecil = new GraphPutusan();

            kecil.addVertex("A");
            kecil.addVertex("B");
            kecil.addVertex("C");
            kecil.addVertex("D");
            kecil.addVertex("E");
            kecil.addVertex("F");
            kecil.addVertex("G");

            // Komponen pertama: A-B-C-D.
            kecil.addEdge("A", "B", 2);
            kecil.addEdge("A", "C", 3);
            kecil.addEdge("B", "D", 1);

            // Komponen kedua: E-F.
            kecil.addEdge("E", "F", 4);

            // G merupakan vertex terisolasi.

            System.out.println("Jumlah vertex: " + kecil.jumlahVertex());
            System.out.println("Jumlah edge  : " + kecil.jumlahEdge());

            System.out.println("\nBFS dari A: " + kecil.bfs("A"));
            System.out.println("DFS dari A: " + kecil.dfs("A"));

            System.out.println("\nBFS dari E: " + kecil.bfs("E"));
            System.out.println("DFS dari E: " + kecil.dfs("E"));

            System.out.println("\nBFS dari G (terisolasi): "
                    + kecil.bfs("G"));
            System.out.println("DFS dari G (terisolasi): "
                    + kecil.dfs("G"));

            System.out.println("\n=== PENGUJIAN KRUSKAL MST/MSF ===");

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
