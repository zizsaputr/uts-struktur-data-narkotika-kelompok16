package strukturdata.tree;

import model.Putusan;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class AVLPutusan {

    private static class Node {
        Putusan data;
        Node left, right;
        int height = 1;

        Node(Putusan data) {
            this.data = data;
        }
    }

    private Node root;
    private int size;
    private int comparisonCount;
    private int rotationCount;

    private int height(Node node) {
        return node == null ? 0 : node.height;
    }

    private int balanceFactor(Node node) {
        return node == null ? 0 :
                height(node.left) - height(node.right);
    }

    private void updateHeight(Node node) {
        node.height = 1 + Math.max(
                height(node.left), height(node.right));
    }

    private Node rotateRight(Node y) {
        Node x = y.left;
        Node temp = x.right;

        x.right = y;
        y.left = temp;

        updateHeight(y);
        updateHeight(x);
        rotationCount++;

        return x;
    }

    private Node rotateLeft(Node x) {
        Node y = x.right;
        Node temp = y.left;

        y.left = x;
        x.right = temp;

        updateHeight(x);
        updateHeight(y);
        rotationCount++;

        return y;
    }

    private Node rebalance(Node node) {
        if (node == null) return null;

        updateHeight(node);
        int bf = balanceFactor(node);

        // Kasus LL
        if (bf > 1 && balanceFactor(node.left) >= 0) {
            return rotateRight(node);
        }

        // Kasus LR
        if (bf > 1 && balanceFactor(node.left) < 0) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

        // Kasus RR
        if (bf < -1 && balanceFactor(node.right) <= 0) {
            return rotateLeft(node);
        }

        // Kasus RL
        if (bf < -1 && balanceFactor(node.right) > 0) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }

    public boolean insert(Putusan data) {
        if (data == null || data.getCaseId() == null) {
            throw new IllegalArgumentException(
                    "Data atau Case ID tidak boleh null");
        }

        boolean[] inserted = {false};
        root = insertNode(root, data, inserted);

        if (inserted[0]) size++;
        return inserted[0];
    }

    private Node insertNode(Node node, Putusan data,
                            boolean[] inserted) {
        if (node == null) {
            inserted[0] = true;
            return new Node(data);
        }

        comparisonCount++;
        int hasil = data.getCaseId()
                .compareTo(node.data.getCaseId());

        if (hasil < 0) {
            node.left = insertNode(node.left, data, inserted);
        } else if (hasil > 0) {
            node.right = insertNode(node.right, data, inserted);
        } else {
            return node;
        }

        if (!inserted[0]) return node;

        return rebalance(node);
    }

    public Putusan search(String caseId) {
        comparisonCount = 0;
        Node current = root;

        while (current != null) {
            comparisonCount++;

            int hasil = caseId.compareTo(
                    current.data.getCaseId());

            if (hasil == 0) return current.data;

            current = hasil < 0
                    ? current.left : current.right;
        }

        return null;
    }

    public boolean delete(String caseId) {
        boolean[] deleted = {false};
        root = deleteNode(root, caseId, deleted);

        if (deleted[0]) size--;
        return deleted[0];
    }

    private Node deleteNode(Node node, String caseId,
                            boolean[] deleted) {
        if (node == null) return null;

        comparisonCount++;
        int hasil = caseId.compareTo(
                node.data.getCaseId());

        if (hasil < 0) {
            node.left = deleteNode(node.left, caseId, deleted);
        } else if (hasil > 0) {
            node.right = deleteNode(node.right, caseId, deleted);
        } else {
            deleted[0] = true;

            if (node.left == null) return node.right;
            if (node.right == null) return node.left;

            Node successor = minimum(node.right);
            node.data = successor.data;

            node.right = deleteMinimum(node.right);
        }

        return rebalance(node);
    }

    private Node minimum(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    private Node deleteMinimum(Node node) {
        if (node.left == null) return node.right;

        node.left = deleteMinimum(node.left);
        return rebalance(node);
    }

    public List<Putusan> preorder() {
        List<Putusan> hasil = new ArrayList<>();
        preorder(root, hasil);
        return hasil;
    }

    private void preorder(Node node, List<Putusan> hasil) {
        if (node == null) return;
        hasil.add(node.data);
        preorder(node.left, hasil);
        preorder(node.right, hasil);
    }

    public List<Putusan> inorder() {
        List<Putusan> hasil = new ArrayList<>();
        inorder(root, hasil);
        return hasil;
    }

    private void inorder(Node node, List<Putusan> hasil) {
        if (node == null) return;
        inorder(node.left, hasil);
        hasil.add(node.data);
        inorder(node.right, hasil);
    }

    public List<Putusan> postorder() {
        List<Putusan> hasil = new ArrayList<>();
        postorder(root, hasil);
        return hasil;
    }

    private void postorder(Node node, List<Putusan> hasil) {
        if (node == null) return;
        postorder(node.left, hasil);
        postorder(node.right, hasil);
        hasil.add(node.data);
    }

    public List<Putusan> levelOrder() {
        List<Putusan> hasil = new ArrayList<>();
        if (root == null) return hasil;

        Queue<Node> antrean = new LinkedList<>();
        antrean.add(root);

        while (!antrean.isEmpty()) {
            Node current = antrean.poll();
            hasil.add(current.data);

            if (current.left != null) antrean.add(current.left);
            if (current.right != null) antrean.add(current.right);
        }

        return hasil;
    }

    public int height() {
        return height(root);
    }

    public int getBalanceFactor() {
        return balanceFactor(root);
    }

    public int size() {
        return size;
    }

    public int getComparisonCount() {
        return comparisonCount;
    }

    public int getRotationCount() {
        return rotationCount;
    }

    public boolean isEmpty() {
        return root == null;
    }
}
