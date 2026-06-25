package librarynet.greedy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class GreedyAlgorithms {
    public static List<Activity> activitySelection(List<Activity> activities) {
        List<Activity> sorted = new ArrayList<>(activities);
        sorted.sort(Comparator.comparingInt(a -> a.finish));
        List<Activity> selected = new ArrayList<>();
        int lastFinish = -1;
        for (Activity activity : sorted) {
            if (activity.start >= lastFinish) {
                selected.add(activity);
                lastFinish = activity.finish;
            }
        }
        return selected;
    }

    public static double fractionalKnapsack(List<ResourceFile> files, int capacity) {
        List<ResourceFile> sorted = new ArrayList<>(files);
        sorted.sort((a, b) -> Double.compare((double) b.value / b.size, (double) a.value / a.size));
        double value = 0;
        int remaining = capacity;
        for (ResourceFile file : sorted) {
            if (remaining == 0) {
                break;
            }
            int take = Math.min(remaining, file.size);
            value += take * ((double) file.value / file.size);
            remaining -= take;
        }
        return Math.round(value * 100.0) / 100.0;
    }

    public static Map<Character, String> huffmanCoding(String text) {
        Map<Character, Integer> frequency = new HashMap<>();
        for (char ch : text.toCharArray()) {
            frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
        }
        PriorityQueue<HuffmanNode> queue = new PriorityQueue<>(Comparator.comparingInt(n -> n.frequency));
        for (Map.Entry<Character, Integer> entry : frequency.entrySet()) {
            queue.add(new HuffmanNode(entry.getKey(), entry.getValue()));
        }
        while (queue.size() > 1) {
            HuffmanNode left = queue.poll();
            HuffmanNode right = queue.poll();
            queue.add(new HuffmanNode('\0', left.frequency + right.frequency, left, right));
        }
        Map<Character, String> codes = new HashMap<>();
        buildCodes(queue.peek(), "", codes);
        return codes;
    }

    public static int greedyCoinChange(int amount, int[] coins) {
        int count = 0;
        for (int coin : coins) {
            while (amount >= coin) {
                amount -= coin;
                count++;
            }
        }
        return amount == 0 ? count : -1;
    }

    public static String designStrategy() {
        return "Greedy chooses the best current option. It works when local optimal choices lead to global optimum.";
    }

    private static void buildCodes(HuffmanNode node, String code, Map<Character, String> codes) {
        if (node == null) {
            return;
        }
        if (node.left == null && node.right == null) {
            codes.put(node.character, code.isEmpty() ? "0" : code);
            return;
        }
        buildCodes(node.left, code + "0", codes);
        buildCodes(node.right, code + "1", codes);
    }

    private static class HuffmanNode {
        char character;
        int frequency;
        HuffmanNode left;
        HuffmanNode right;

        HuffmanNode(char character, int frequency) {
            this.character = character;
            this.frequency = frequency;
        }

        HuffmanNode(char character, int frequency, HuffmanNode left, HuffmanNode right) {
            this.character = character;
            this.frequency = frequency;
            this.left = left;
            this.right = right;
        }
    }
}
