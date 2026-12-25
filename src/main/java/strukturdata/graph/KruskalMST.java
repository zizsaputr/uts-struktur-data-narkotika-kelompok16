package strukturdata.graph;

import java.util.*;

public class KruskalMST {

    public static class HasilMST {
        private final List<GraphPutusan.Edge> edges;
        private final double totalBobot;
        private final int jumlahKomponen;

        public HasilMST(
                List<GraphPutusan.Edge> edges,
                double totalBobot,
                int jumlahKomponen) {
            this.edges = edges;
            this.totalBobot = totalBobot;
            this.jumlahKomponen = jumlahKomponen;
        }

        public List<GraphPutusan.Edge> getEdges() {
            return edges;
        }

        public double getTotalBobot() {
            return totalBobot;
        }

        public int getJumlahKomponen() {
            return jumlahKomponen;
        }
    }

    private static class DisjointSet {
        private final Map<String, String> parent = new HashMap<>();
        private final Map<String, Integer> rank = new HashMap<>();

        public DisjointSet(Collection<String> vertices) {
            for (String vertex : vertices) {
                parent.put(vertex, vertex);
                rank.put(vertex, 0);
            }
        }

        private String find(String vertex) {
            if (!parent.get(vertex).equals(vertex)) {
                parent.put(vertex, find(parent.get(vertex)));
            }
            return parent.get(vertex);
        }

        private boolean union(String a, String b) {
            String rootA = find(a);
            String rootB = find(b);

            if (rootA.equals(rootB)) return false;

            if (rank.get(rootA) < rank.get(rootB)) {
                parent.put(rootA, rootB);
            } else if (rank.get(rootA) > rank.get(rootB)) {
                parent.put(rootB, rootA);
            } else {
                parent.put(rootB, rootA);
                rank.put(rootA, rank.get(rootA) + 1);
            }

            return true;
        }
    }

    public HasilMST cariMST(GraphPutusan graph) {
        List<GraphPutusan.Edge> semuaEdge =
                new ArrayList<>(graph.getAllEdges());

        semuaEdge.sort(
                Comparator.comparingDouble(GraphPutusan.Edge::getBobot));

        DisjointSet ds = new DisjointSet(
                graph.getWeightedAdjacencyList().keySet());

        List<GraphPutusan.Edge> terpilih = new ArrayList<>();
        double totalBobot = 0;

        for (GraphPutusan.Edge edge : semuaEdge) {
            if (ds.union(edge.getAsal(), edge.getTujuan())) {
                terpilih.add(edge);
                totalBobot += edge.getBobot();
            }
        }

        Set<String> komponen = new HashSet<>();

        for (String vertex :
                graph.getWeightedAdjacencyList().keySet()) {
            komponen.add(ds.find(vertex));
        }

        return new HasilMST(
                terpilih, totalBobot, komponen.size());
    }

    public void tampilkanHasil(HasilMST hasil) {
        System.out.println("=== HASIL KRUSKAL (MST/MSF) ===");

        for (GraphPutusan.Edge edge : hasil.getEdges()) {
            System.out.printf(
                    "%s -- %s | Bobot: %.4f gram%n",
                    edge.getAsal(),
                    edge.getTujuan(),
                    edge.getBobot());
        }

        System.out.println("Jumlah edge terpilih : "
                + hasil.getEdges().size());

        System.out.println("Jumlah komponen      : "
                + hasil.getJumlahKomponen());

        System.out.printf("Total bobot           : %.4f gram%n",
                hasil.getTotalBobot());

        if (hasil.getJumlahKomponen() > 1) {
            System.out.println(
                    "Hasil berupa Minimum Spanning Forest (MSF).");
        } else {
            System.out.println(
                    "Hasil berupa Minimum Spanning Tree (MST).");
        }
    }
}