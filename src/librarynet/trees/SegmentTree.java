package librarynet.trees;

public class SegmentTree {
    private final int[] tree;
    private final int n;

    public SegmentTree(int[] values) {
        n = values.length;
        tree = new int[n * 4];
        build(values, 0, 0, n - 1);
    }

    public int rangeSum(int left, int right) {
        return querySum(0, 0, n - 1, left, right);
    }

    public int rangeMax(int left, int right) {
        return queryMax(0, 0, n - 1, left, right);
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

    private int querySum(int node, int start, int end, int left, int right) {
        if (right < start || end < left) {
            return 0;
        }
        if (left <= start && end <= right) {
            return tree[node];
        }
        int mid = (start + end) / 2;
        return querySum(node * 2 + 1, start, mid, left, right)
                + querySum(node * 2 + 2, mid + 1, end, left, right);
    }

    private int queryMax(int node, int start, int end, int left, int right) {
        if (right < start || end < left) {
            return Integer.MIN_VALUE;
        }
        if (start == end) {
            return tree[node];
        }
        int mid = (start + end) / 2;
        return Math.max(queryMax(node * 2 + 1, start, mid, left, right),
                queryMax(node * 2 + 2, mid + 1, end, left, right));
    }
}
