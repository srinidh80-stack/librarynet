package librarynet.sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

import librarynet.model.Book;

public class SortingAlgorithms {
    public static void mergeSortByTitle(List<Book> books) {
        if (books.size() <= 1) {
            return;
        }
        int mid = books.size() / 2;
        List<Book> left = new ArrayList<>(books.subList(0, mid));
        List<Book> right = new ArrayList<>(books.subList(mid, books.size()));
        mergeSortByTitle(left);
        mergeSortByTitle(right);
        merge(books, left, right);
    }

    public static void quickSortByPopularity(List<Book> books, int low, int high) {
        if (low < high) {
            int pivot = partition(books, low, high);
            quickSortByPopularity(books, low, pivot - 1);
            quickSortByPopularity(books, pivot + 1, high);
        }
    }

    public static List<Book> heapSortByBorrowCount(List<Book> books) {
        PriorityQueue<Book> heap = new PriorityQueue<>(Comparator.comparingInt(b -> b.borrowCount));
        heap.addAll(books);
        List<Book> sorted = new ArrayList<>();
        while (!heap.isEmpty()) {
            sorted.add(heap.poll());
        }
        Collections.reverse(sorted);
        return sorted;
    }

    public static List<Book> countingSortById(List<Book> books) {
        int maxId = books.stream().mapToInt(book -> book.id).max().orElse(0);
        Book[] table = new Book[maxId + 1];
        for (Book book : books) {
            table[book.id] = book;
        }
        List<Book> result = new ArrayList<>();
        for (Book book : table) {
            if (book != null) {
                result.add(book);
            }
        }
        return result;
    }

    public static int[] radixSortIds(int[] ids) {
        int max = 0;
        for (int id : ids) {
            max = Math.max(max, id);
        }
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingByDigit(ids, exp);
        }
        return ids;
    }

    public static String benchmarkSummary() {
        return "Merge: O(n log n) stable. Quick: average O(n log n), worst O(n^2). Heap: O(n log n). "
                + "Counting/Radix: near O(n+k) for integer keys.";
    }

    private static void merge(List<Book> books, List<Book> left, List<Book> right) {
        int i = 0;
        int j = 0;
        int k = 0;
        while (i < left.size() && j < right.size()) {
            if (left.get(i).title.compareToIgnoreCase(right.get(j).title) <= 0) {
                books.set(k++, left.get(i++));
            } else {
                books.set(k++, right.get(j++));
            }
        }
        while (i < left.size()) {
            books.set(k++, left.get(i++));
        }
        while (j < right.size()) {
            books.set(k++, right.get(j++));
        }
    }

    private static int partition(List<Book> books, int low, int high) {
        int pivot = books.get(high).popularity;
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (books.get(j).popularity >= pivot) {
                i++;
                Collections.swap(books, i, j);
            }
        }
        Collections.swap(books, i + 1, high);
        return i + 1;
    }

    private static void countingByDigit(int[] values, int exp) {
        int[] output = new int[values.length];
        int[] count = new int[10];
        for (int value : values) {
            count[(value / exp) % 10]++;
        }
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }
        for (int i = values.length - 1; i >= 0; i--) {
            int digit = (values[i] / exp) % 10;
            output[count[digit] - 1] = values[i];
            count[digit]--;
        }
        System.arraycopy(output, 0, values, 0, values.length);
    }
}
