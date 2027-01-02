package strukturdata.graph;

import java.util.*;

public class GraphOperationTest {

    private static void cek(boolean kondisi, String pesan) {
        if (!kondisi) {
            throw new AssertionError("GAGAL: " + pesan);
        }
        System.out.println("[LULUS] " + pesan);
    }

    private static boolean tidakAdaEdgeMenggantung(GraphPutusan graph) {
        Map<String, List<GraphPutusan.Edge>> daftar =
                graph.getWeightedAdjacencyList();

        for (String asal : daftar.keySet()) {
            for (GraphPutusan.Edge edge : daftar.get(asal)) {
                if (!daftar.containsKey(edge.getTujuan())) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {

        GraphPutusan graph = new GraphPutusan();

        System.out.println("=== PENGUJIAN LENGKAP OPERASI GRAPH ===");

        // 1. Tambah vertex
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");
        graph.addVertex("");
        graph.addVertex(null);

        cek(graph.jumlahVertex() == 4, "Tambah 4 vertex valid");
        cek(graph.containsVertex("A"), "Pencarian vertex A");
        cek(!graph.containsVertex("Z"), "Pencarian vertex yang tidak ada");

        // 2. Tambah edge dan membentuk siklus A-B-C-A
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 2);
        graph.addEdge("C", "A", 3);

        cek(graph.jumlahEdge() == 3, "Tambah 3 edge membentuk siklus");
        cek(graph.bfs("A").equals(Arrays.asList("A", "B", "C")),
                "BFS pada graph bersiklus tanpa duplikasi");
        cek(graph.dfs("A").size() == 3
                        && new HashSet<>(graph.dfs("A")).size() == 3,
                "DFS pada graph bersiklus tanpa duplikasi");

        // 3. Edge duplikat dan input tidak valid
        graph.addEdge("A", "B", 9);
        graph.addEdge("A", "A", 1);
        graph.addEdge("A", "D", -1);
        graph.addEdge("A", "D", Double.NaN);
        graph.addEdge("A", "D", Double.POSITIVE_INFINITY);

        cek(graph.jumlahEdge() == 3,
                "Edge duplikat dan input tidak valid ditolak");
        cek(graph.bfs("D").equals(Collections.singletonList("D")),
                "Vertex D tetap terisolasi");

        // 4. Hapus edge
        graph.removeEdge("A", "B");

        cek(graph.jumlahEdge() == 2, "Hapus edge A-B");
        cek(!graph.getAdjacencyList().get("A").contains("B"),
                "Edge A-B hilang dari sisi A");
        cek(!graph.getAdjacencyList().get("B").contains("A"),
                "Edge A-B hilang dari sisi B");

        // 5. Hapus vertex dan periksa edge menggantung
        graph.removeVertex("B");

        cek(!graph.containsVertex("B"), "Vertex B berhasil dihapus");
        cek(tidakAdaEdgeMenggantung(graph),
                "Tidak ada edge menggantung setelah vertex B dihapus");
        cek(graph.jumlahEdge() == 1,
                "Edge A-C tetap tersedia setelah B dihapus");

        graph.removeVertex("C");

        cek(tidakAdaEdgeMenggantung(graph),
                "Tidak ada edge menggantung setelah vertex C dihapus");
        cek(graph.jumlahEdge() == 0,
                "Seluruh edge yang terhubung ke C ikut terhapus");

        // 6. Hapus vertex yang tidak ada
        graph.removeVertex("Z");
        cek(graph.jumlahVertex() == 2,
                "Menghapus vertex yang tidak ada tidak merusak graph");

        // 7. Hapus edge yang tidak ada
        graph.removeEdge("A", "Z");
        cek(graph.jumlahEdge() == 0,
                "Menghapus edge yang tidak ada tidak merusak graph");

        System.out.println("\n=== SEMUA PENGUJIAN GRAPH BERHASIL ===");
    }
}
