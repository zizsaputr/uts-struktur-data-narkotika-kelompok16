
package strukturdata.graph;

public class GraphOperationTest {

    public static void main(String[] args) {

        GraphPutusan graph = new GraphPutusan();

        System.out.println("=== PENGUJIAN OPERASI GRAPH ===");

        // 1. Menambahkan vertex
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");

        System.out.println("\n1. TAMBAH VERTEX");
        System.out.println("Jumlah vertex: " + graph.jumlahVertex());
        System.out.println("Vertex A tersedia: " + graph.containsVertex("A"));

        // 2. Menambahkan edge
        graph.addEdge("A", "B", 2.0);
        graph.addEdge("A", "C", 3.0);
        graph.addEdge("B", "D", 1.0);

        System.out.println("\n2. TAMBAH EDGE");
        System.out.println("Jumlah edge: " + graph.jumlahEdge());
        graph.tampilkanGraph();

        // 3. Menguji pencarian vertex
        System.out.println("\n3. PENCARIAN VERTEX");
        System.out.println("Vertex A ditemukan: " + graph.containsVertex("A"));
        System.out.println("Vertex Z ditemukan: " + graph.containsVertex("Z"));

        // 4. Menghapus edge
        graph.removeEdge("A", "B");

        System.out.println("\n4. HAPUS EDGE A-B");
        System.out.println("Jumlah edge setelah penghapusan: " + graph.jumlahEdge());
        System.out.println("A masih terhubung dengan B: "
                + graph.getAdjacencyList().get("A").contains("B"));

        // 5. Menghapus vertex
        graph.removeVertex("C");

        System.out.println("\n5. HAPUS VERTEX C");
        System.out.println("Jumlah vertex setelah penghapusan: " + graph.jumlahVertex());
        System.out.println("Jumlah edge setelah penghapusan: " + graph.jumlahEdge());
        System.out.println("Vertex C masih tersedia: " + graph.containsVertex("C"));

        // 6. Menampilkan graph akhir
        System.out.println("\n6. GRAPH AKHIR");
        graph.tampilkanGraph();

        System.out.println("\n=== PENGUJIAN SELESAI ===");
    }
}
