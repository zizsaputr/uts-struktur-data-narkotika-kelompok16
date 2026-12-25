package strukturdata.tree;

import model.Putusan;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BSTPutusan {

    private static class Node {
        Putusan data;
        Node left, right;

        Node(Putusan data) {
            this.data = data;
        }
    }

    private Node root;
    private int size;
    private int comparisonCount;

    public boolean insert(Putusan data) {
        if (data == null || data.getCaseId() == null) {
            throw new IllegalArgumentException("Data atau Case ID tidak boleh null");
        }

        if (root == null) {
            root = new Node(data);
            size++;
            return true;
        }

        Node current = root;

        while (true) {
            comparisonCount++;
            int hasil = data.getCaseId().compareTo(current.data.getCaseId());

            if (hasil == 0) return false;

            if (hasil < 0) {
                if (current.left == null) {
                    current.left = new Node(data);
                    size++;
                    return true;
                }
                current = current.left;
            } else {
                if (current.right == null) {
                    current.right = new Node(data);
                    size++;
                    return true;
                }
                current = current.right;
            }
        }
    }

    public Putusan search(String caseId) {
        comparisonCount = 0;
        Node current = root;

        while (current != null) {
            comparisonCount++;
            int hasil = caseId.compareTo(current.data.getCaseId());

            if (hasil == 0) return current.data;

            current = hasil < 0 ? current.left : current.right;
        }

        return null;
    }

    public boolean delete(String caseId) {
        if (search(caseId) == null) return false;
        root = deleteNode(root, caseId);
        size--;
        return true;
    }

    private Node deleteNode(Node node, String caseId) {
        if (node == null) return null;

        int hasil = caseId.compareTo(node.data.getCaseId());

        if (hasil < 0) {
            node.left = deleteNode(node.left, caseId);
        } else if (hasil > 0) {
            node.right = deleteNode(node.right, caseId);
        } else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;

            Node successor = minimum(node.right);
            node.data = successor.data;
            node.right = deleteNode(node.right, successor.data.getCaseId());
        }

        return node;
    }

    private Node minimum(Node node) {
        while (node.left != null) node = node.left;
        return node;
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

    private int height(Node node) {
        if (node == null) return 0;
        return 1 + Math.max(height(node.left), height(node.right));
    }

    public int size() {
        return size;
    }

    public int getComparisonCount() {
        return comparisonCount;
    }

    public boolean isEmpty() {
        return root == null;
    }
}
