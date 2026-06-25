package librarynet.trees;

import java.util.ArrayList;
import java.util.List;

import librarynet.model.Book;

public class AVLCatalog {
    private Node root;

    public void insert(Book book) {
        root = insert(root, book);
    }

    public void delete(int id) {
        root = delete(root, id);
    }

    public Book search(int id) {
        Node current = root;
        while (current != null) {
            if (id == current.book.id) {
                return current.book;
            }
            current = id < current.book.id ? current.left : current.right;
        }
        return null;
    }

    public List<Book> inOrder() {
        List<Book> result = new ArrayList<>();
        inOrder(root, result);
        return result;
    }

    public int height() {
        return height(root);
    }

    public String rotationsSummary() {
        return "AVL uses LL, RR, LR, and RL rotations to keep height O(log n).";
    }

    public String compareWithBST() {
        return "BST is simpler but may become skewed; AVL adds rotations and guarantees O(log n) search.";
    }

    private Node insert(Node node, Book book) {
        if (node == null) {
            return new Node(book);
        }
        if (book.id < node.book.id) {
            node.left = insert(node.left, book);
        } else if (book.id > node.book.id) {
            node.right = insert(node.right, book);
        } else {
            return node;
        }
        return rebalance(node);
    }

    private Node delete(Node node, int id) {
        if (node == null) {
            return null;
        }
        if (id < node.book.id) {
            node.left = delete(node.left, id);
        } else if (id > node.book.id) {
            node.right = delete(node.right, id);
        } else {
            if (node.left == null || node.right == null) {
                node = node.left != null ? node.left : node.right;
            } else {
                Node successor = min(node.right);
                node.book = successor.book;
                node.right = delete(node.right, successor.book.id);
            }
        }
        return node == null ? null : rebalance(node);
    }

    private Node rebalance(Node node) {
        node.height = 1 + Math.max(height(node.left), height(node.right));
        int balance = balance(node);
        if (balance > 1) {
            if (balance(node.left) < 0) {
                node.left = rotateLeft(node.left);
            }
            return rotateRight(node);
        }
        if (balance < -1) {
            if (balance(node.right) > 0) {
                node.right = rotateRight(node.right);
            }
            return rotateLeft(node);
        }
        return node;
    }

    private Node rotateRight(Node y) {
        Node x = y.left;
        Node t2 = x.right;
        x.right = y;
        y.left = t2;
        y.height = 1 + Math.max(height(y.left), height(y.right));
        x.height = 1 + Math.max(height(x.left), height(x.right));
        return x;
    }

    private Node rotateLeft(Node x) {
        Node y = x.right;
        Node t2 = y.left;
        y.left = x;
        x.right = t2;
        x.height = 1 + Math.max(height(x.left), height(x.right));
        y.height = 1 + Math.max(height(y.left), height(y.right));
        return y;
    }

    private Node min(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    private int height(Node node) {
        return node == null ? 0 : node.height;
    }

    private int balance(Node node) {
        return node == null ? 0 : height(node.left) - height(node.right);
    }

    private void inOrder(Node node, List<Book> result) {
        if (node != null) {
            inOrder(node.left, result);
            result.add(node.book);
            inOrder(node.right, result);
        }
    }

    private static class Node {
        Book book;
        Node left;
        Node right;
        int height = 1;

        Node(Book book) {
            this.book = book;
        }
    }
}
