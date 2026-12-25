package strukturdata.graph;

import model.Putusan;
import strukturdata.CSVImporter;
import strukturdata.StrukturDataUtama;

public class GraphExperimentTest {

    public static void main(String[] args) {
        StrukturDataUtama<Putusan> data = new StrukturDataUtama<>();
        CSVImporter importer = new CSVImporter();

        try {
            importer.importCSV("data/putusan-50.csv", data);

            int[] ukuran = {10, 25, 50};

            System.out.println("=== EKSPERIMEN GRAPH DAN MST ===");
            System.out.printf("%-10s %-12s %-12s %-15s %-15s%n",
                    "Data", "Vertex", "Edge", "Komponen", "Edge MST");

            for (int jumlah : ukuran) {
                StrukturDataUtama<Putusan> subset =
                        new StrukturDataUtama<>();

                for (int i = 0; i < jumlah; i++) {
                    subset.add(data.get(i));
                }

                GraphPutusan graph = new GraphPutusan();
                graph.buildFromData(subset, 2);

                KruskalMST kruskal = new KruskalMST();
                KruskalMST.HasilMST hasil =
                        kruskal.cariMST(graph);

                System.out.printf("%-10d %-12d %-12d %-15d %-15d%n",
                        jumlah,
                        graph.jumlahVertex(),
                        graph.jumlahEdge(),
                        hasil.getJumlahKomponen(),
                        hasil.getEdges().size());

                System.out.printf(
                        "Total bobot MST/MSF untuk %d data: %.4f gram%n",
                        jumlah, hasil.getTotalBobot());
            }

            System.out.println("\n=== EKSPERIMEN SELESAI ===");

        } catch (Exception e) {
            System.out.println("Pengujian gagal: " + e.getMessage());
            e.printStackTrace();
        }
    }
}