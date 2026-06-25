package librarynet.trees;

public class LazySegmentTree {
    private final int[] tree;
    private final int[] lazy;
    private final int n;

    public LazySegmentTree(int[] values) {
        n = values.length;
        tree = new int[n * 4];
        lazy = new int[n * 4];
        build(values, 0, 0, n - 1);
    }

    public void rangeAdd(int left, int right, int value) {
        rangeAdd(0, 0, n - 1, left, right, value);
    }

    public int rangeSum(int left, int right) {
        return rangeSum(0, 0, n - 1, left, right);
    }

    private void build(int[] values, int node, int start, int end) {
        if (start == end) {
            tree[node] = values[start];
            return;
        }
        int mid = (start + end) / 2;
        build(values, node * 2 + 1, start, mid);
        build(values, node * 2 + 2, mid + 1, end);
        tree[node] = tree[node * 2 + 1] + tree[node * 2 + 2];
    }

    private void push(int node, int start, int end) {
        if (lazy[node] != 0) {
            tree[node] += (end - start + 1) * lazy[node];
            if (start != end) {
                lazy[node * 2 + 1] += lazy[node];
                lazy[node * 2 + 2] += lazy[node];
            }
            lazy[node] = 0;
        }
    }

    private void rangeAdd(int node, int start, int end, int left, int right, int value) {
        push(node, start, end);
        if (right < start || end < left) {
            return;
        }
        if (left <= start && end <= right) {
            lazy[node] += value;
            push(node, start, end);
            return;
        }
        int mid = (start + end) / 2;
        rangeAdd(node * 2 + 1, start, mid, left, right, value);
        rangeAdd(node * 2 + 2, mid + 1, end, left, right, value);
        tree[node] = tree[node * 2 + 1] + tree[node * 2 + 2];
    }

    private int rangeSum(int node, int start, int end, int left, int right) {
        push(node, start, end);
        if (right < start || end < left) {
            return 0;
        }
        if (left <= start && end <= right) {
            return tree[node];
        }
        int mid = (start + end) / 2;
        return rangeSum(node * 2 + 1, start, mid, left, right)
                + rangeSum(node * 2 + 2, mid + 1, end, left, right);
    }
}
