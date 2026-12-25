package strukturdata.tree;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementasi Binary Tree Generic.
 * @param <T> tipe data yang disimpan.
 */
public class BinaryTree<T> {

    public static class Node<T> {
        private T data;
        private Node<T> left;
        private Node<T> right;

        public Node(T data) {
            this.data = data;
        }

        public T getData() {
            return data;
        }

        public Node<T> getLeft() {
            return left;
        }

        public Node<T> getRight() {
            return right;
        }
    }

    private Node<T> root;

    public void setRoot(T data) {
        root = new Node<>(data);
    }

    public Node<T> getRoot() {
        return root;
    }

    public void setLeft(Node<T> parent, T data) {
        if (parent == null) {
            throw new IllegalArgumentException("Parent tidak boleh null");
        }
        parent.left = new Node<>(data);
    }

    public void setRight(Node<T> parent, T data) {
        if (parent == null) {
            throw new IllegalArgumentException("Parent tidak boleh null");
        }
        parent.right = new Node<>(data);
    }

    public List<T> preorder() {
        List<T> result = new ArrayList<>();
        preorder(root, result);
        return result;
    }

    private void preorder(Node<T> node, List<T> result) {
        if (node == null) return;

        result.add(node.data);
        preorder(node.left, result);
        preorder(node.right, result);
    }

    public List<T> inorder() {
        List<T> result = new ArrayList<>();
        inorder(root, result);
        return result;
    }

    private void inorder(Node<T> node, List<T> result) {
        if (node == null) return;

        inorder(node.left, result);
        result.add(node.data);
        inorder(node.right, result);
    }

    public List<T> postorder() {
        List<T> result = new ArrayList<>();
        postorder(root, result);
        return result;
    }

    private void postorder(Node<T> node, List<T> result) {
        if (node == null) return;

        postorder(node.left, result);
        postorder(node.right, result);
        result.add(node.data);
    }

    public int height() {
        return height(root);
    }

    private int height(Node<T> node) {
        if (node == null) return 0;

        return 1 + Math.max(
                height(node.left),
                height(node.right)
        );
    }
}
