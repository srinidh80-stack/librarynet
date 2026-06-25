package librarynet.trees;

import java.util.ArrayList;
import java.util.List;

import librarynet.model.Book;

public class BSTCatalog {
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

    public List<Book> preOrder() {
        List<Book> result = new ArrayList<>();
        preOrder(root, result);
        return result;
    }

    public List<Book> postOrder() {
        List<Book> result = new ArrayList<>();
        postOrder(root, result);
        return result;
    }

    public String complexityAnalysis() {
        return "BST search/insert/delete: average O(log n), worst O(n); traversal: O(n).";
    }

    private Node insert(Node node, Book book) {
        if (node == null) {
            return new Node(book);
        }
        if (book.id < node.book.id) {
            node.left = insert(node.left, book);
        } else if (book.id > node.book.id) {
            node.right = insert(node.right, book);
        }
        return node;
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
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            }
            Node successor = min(node.right);
            node.book = successor.book;
            node.right = delete(node.right, successor.book.id);
        }
        return node;
    }

    private Node min(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    private void inOrder(Node node, List<Book> result) {
        if (node != null) {
            inOrder(node.left, result);
            result.add(node.book);
            inOrder(node.right, result);
        }
    }

    private void preOrder(Node node, List<Book> result) {
        if (node != null) {
            result.add(node.book);
            preOrder(node.left, result);
            preOrder(node.right, result);
        }
    }

    private void postOrder(Node node, List<Book> result) {
        if (node != null) {
            postOrder(node.left, result);
            postOrder(node.right, result);
            result.add(node.book);
        }
    }

    private static class Node {
        Book book;
        Node left;
        Node right;

        Node(Book book) {
            this.book = book;
        }
    }
}
