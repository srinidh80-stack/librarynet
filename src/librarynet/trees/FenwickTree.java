package librarynet.trees;

public class FenwickTree {
    private final int[] bit;

    public FenwickTree(int[] values) {
        bit = new int[values.length + 1];
        for (int i = 0; i < values.length; i++) {
            add(i + 1, values[i]);
        }
    }

    public void add(int index, int value) {
        while (index < bit.length) {
            bit[index] += value;
            index += index & -index;
        }
    }

    public int prefixSum(int index) {
        int sum = 0;
        while (index > 0) {
            sum += bit[index];
            index -= index & -index;
        }
        return sum;
    }

    public int rangeSum(int left, int right) {
        return prefixSum(right) - prefixSum(left - 1);
    }
}
