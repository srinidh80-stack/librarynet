package librarynet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import librarynet.data.DemoData;
import librarynet.dp.DynamicProgramming;
import librarynet.graph.KnowledgeGraph;
import librarynet.greedy.Activity;
import librarynet.greedy.GreedyAlgorithms;
import librarynet.greedy.ResourceFile;
import librarynet.model.Book;
import librarynet.model.Member;
import librarynet.service.BorrowRecord;
import librarynet.service.LibraryManager;
import librarynet.sorting.SortingAlgorithms;
import librarynet.trees.FenwickTree;
import librarynet.trees.LazySegmentTree;
import librarynet.trees.SegmentTree;
public class LibraryNetApp {
    private final Scanner scanner = new Scanner(System.in);
    private final LibraryManager library = new LibraryManager();

    public static void main(String[] args) {
        new LibraryNetApp().run();
    }
    private void run() {
        System.out.println("===== LibraryNet - Digital Library Management =====");
        System.out.print("Load sample library data? (y/n): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
            loadSampleData();
            System.out.println("Sample books and members loaded.");
        }
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1:
                	
                    addBookFromUser();
                    
                    break;
                case 2:
                    addMemberFromUser();
                    break;
                case 3:
                    displayBooks();
                    break;
                case 4:
                    displayMembers();
                    break;
                case 5:
                    searchBooks();
                    break;
                case 6:
                    borrowBook();
                    break;
                case 7:
                    returnBook();
                    break;
                case 8:
                    displayBorrowRecords();
                    break;
                case 9:
                    displayAnalytics();
                    break;
                case 10:
                    runDsaConceptDemo();
                    break;
                case 0:
                    running = false;
                    System.out.println("Thank you for using LibraryNet.");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
    private void printMenu() {
        System.out.println();
        System.out.println("--------------- MENU ---------------");
        System.out.println("1. Add Book");
        System.out.println("2. Add Member / Customer");
        System.out.println("3. Display Available Books");
        System.out.println("4. Display Members");
        System.out.println("5. Search Book");
        System.out.println("6. Borrow Book");
        System.out.println("7. Return Book");
        System.out.println("8. Display Borrow Records");
        System.out.println("9. Display Library Analytics");
        System.out.println("10. Show DSA Concepts Used");
        System.out.println("0. Exit");
    }

    private void loadSampleData() {
        DemoData data = DemoData.create();
        for (Book book : data.books) {
            library.addBook(book, 2);
        }
        for (Member member : data.members) {
            library.addMember(member);
        }
    }
    private void addBookFromUser() {
        int id = readInt("Book ID: ");
        System.out.print("Book title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Author: ");
        String author = scanner.nextLine().trim();
        System.out.print("Category: ");
        String category = scanner.nextLine().trim();
        int year = readInt("Publication year: ");
        int popularity = readInt("Popularity score: ");
        int borrowCount = readInt("Previous borrow count: ");
        int copies = readInt("Available copies: ");
        library.addBook(new Book(id, title, author, category, year, popularity, borrowCount), copies);
        System.out.println("Book added successfully.");
    }
    private void addMemberFromUser() {
        int id = readInt("Member/Customer ID: ");
        System.out.print("Member/Customer name: ");
        String name = scanner.nextLine().trim();
        library.addMember(new Member(id, name));
        System.out.println("Member added successfully.");
    }
    private void displayBooks() {
        if (!library.hasBooks()) {
            System.out.println("No books available. Add books first.");
            return;
        }
        System.out.println("\nBookID | Title | Author | Category | Year | Popularity | Borrowed | Copies");
        for (Book book : library.getBooksSortedById()) {
            System.out.println(book + " | copies=" + library.availableCopies(book.id));
        }
    }
    private void displayMembers() {
        if (!library.hasMembers()) {
            System.out.println("No members available. Add members first.");
            return;
        }
        System.out.println("\nMembers:");
        for (Member member : library.getMembers()) {
            System.out.println(member);
        }
    }
    private void searchBooks() {
        System.out.println("1. Search by Book ID");
        System.out.println("2. Search by title");
        System.out.println("3. Range search by publication year");
        int choice = readInt("Choose search type: ");
        if (choice == 1) {
            int id = readInt("Enter Book ID: ");
            Book book = library.searchById(id);
            System.out.println(book == null ? "Book not found." : book + " | copies=" + library.availableCopies(book.id));
        } else if (choice == 2) {
            System.out.print("Enter title keyword: ");
            List<Book> books = library.searchByTitle(scanner.nextLine().trim());
            printBookList(books);
        } else if (choice == 3) {
            int start = readInt("Start year: ");
            int end = readInt("End year: ");
            printBookList(library.rangeByYear(start, end));
        } else {
            System.out.println("Invalid search type.");
        }
    }
    private void borrowBook() {
        if (!library.hasBooks() || !library.hasMembers()) {
            System.out.println("Add at least one book and one member before borrowing.");
            return;
            }
        displayMembers();
        int memberId = readInt("Enter borrowing member/customer ID: ");
        displayBooks();
        int bookId = readInt("Enter Book ID to borrow: ");
        BorrowRecord record = library.borrowBook(memberId, bookId);
        if (record == null) {
            System.out.println("Borrow failed. Check member ID, book ID, or available copies.");
            return;
        }
        System.out.println("Book borrowed successfully.");
        System.out.println(record);
    }
    private void returnBook() {
        List<BorrowRecord> active = library.getActiveBorrowRecords();
        if (active.isEmpty()) {
            System.out.println("No active borrow records.");
            return;
        }
        System.out.println("\nActive borrow records:");
        for (BorrowRecord record : active) {
            System.out.println(record);
        }
        int recordId = readInt("Enter RecordID to return: ");
        System.out.println(library.returnBook(recordId) ? "Book returned successfully." : "Return failed. Record not active/found.");
    }
    private void displayBorrowRecords() {
        List<BorrowRecord> records = library.getBorrowRecords();
        if (records.isEmpty()) {
            System.out.println("No borrow records yet.");
            return;
        }
        System.out.println("\nBorrow Records:");
        for (BorrowRecord record : records) {
            System.out.println(record);
        }
    }
    private void displayAnalytics() {
        int[] monthlyBorrowing = DemoData.create().monthlyBorrowing;
        SegmentTree segmentTree = new SegmentTree(monthlyBorrowing);
        LazySegmentTree lazySegmentTree = new LazySegmentTree(monthlyBorrowing);
        FenwickTree fenwickTree = new FenwickTree(monthlyBorrowing);
        System.out.println("\nLibrary Usage Analytics");
        System.out.println("Segment Tree range sum for months 1-6: " + segmentTree.rangeSum(0, 5));
        System.out.println("Segment Tree max borrowing for months 1-6: " + segmentTree.rangeMax(0, 5));
        lazySegmentTree.rangeAdd(0, 2, 5);
        System.out.println("Lazy Segment Tree after +5 update to months 1-3, sum: " + lazySegmentTree.rangeSum(0, 2));
        System.out.println("Fenwick Tree cumulative borrowing months 1-6: " + fenwickTree.rangeSum(1, 6));
        System.out.println("Current active borrowed books: " + library.getActiveBorrowRecords().size());
    }
    private void runDsaConceptDemo() {
        DemoData data = DemoData.create();
        KnowledgeGraph graph = data.graph;
        List<Book> mergeSorted = new ArrayList<>(data.books);
        List<Book> quickSorted = new ArrayList<>(data.books);
        SortingAlgorithms.mergeSortByTitle(mergeSorted);
        SortingAlgorithms.quickSortByPopularity(quickSorted, 0, quickSorted.size() - 1);
        System.out.println("\nDSA Concepts Used in LibraryNet");
        System.out.println("BST/AVL: BookID indexing and fast search.");
        System.out.println("B-Tree/B+ Tree: Database indexing and year/category range queries.");
        System.out.println("Segment/Fenwick Tree: Borrowing analytics.");
        System.out.println("BFS from Algorithms: " + graph.bfs("Algorithms"));
        System.out.println("DFS from Algorithms: " + graph.dfs("Algorithms"));
        System.out.println("Prim MST cost: " + graph.primMstCost());
        System.out.println("Kruskal MST cost: " + graph.kruskalMstCost());
        System.out.println("Dijkstra Algorithms -> AI: " + graph.dijkstra("Algorithms", "AI"));
        System.out.println("Bellman-Ford Algorithms -> AI: " + graph.bellmanFord("Algorithms", "AI"));
        System.out.println("Topological sort: " + graph.topologicalSort());
        System.out.println("SCC: " + graph.stronglyConnectedComponents());
        System.out.println("Merge Sort by title: " + mergeSorted);
        System.out.println("Quick Sort by popularity: " + quickSorted);
        System.out.println("Heap Sort by borrow count: " + SortingAlgorithms.heapSortByBorrowCount(data.books));
        System.out.println("Counting Sort by BookID: " + SortingAlgorithms.countingSortById(data.books));
        System.out.println("Radix Sort BookIDs: " + Arrays.toString(SortingAlgorithms.radixSortIds(new int[] { 105, 108, 101, 116, 112 })));
        System.out.println("Activity Selection: " + GreedyAlgorithms.activitySelection(Arrays.asList(
                new Activity("Seminar Hall", 1, 3),
                new Activity("Digital Lab", 2, 5),
                new Activity("Reading Room", 4, 7),
                new Activity("Research Desk", 8, 10))));
        System.out.println("Fractional Knapsack: " + GreedyAlgorithms.fractionalKnapsack(Arrays.asList(
                new ResourceFile("Journal Archive", 40, 70),
                new ResourceFile("Video Lectures", 30, 66),
                new ResourceFile("E-Books", 25, 40)), 60));
        System.out.println("Huffman Coding: " + GreedyAlgorithms.huffmanCoding("LIBRARY"));
        System.out.println("0/1 Knapsack: "
                + DynamicProgramming.zeroOneKnapsack(new int[] { 1200, 800, 1500, 700 }, new int[] { 8, 5, 10, 4 }, 2500));
        System.out.println("LCS LIBRARY/BINARY: " + DynamicProgramming.longestCommonSubsequence("LIBRARY", "BINARY"));
        System.out.println("LIS trend: " + DynamicProgramming.longestIncreasingSubsequence(new int[] { 4, 7, 5, 9, 11, 8, 13, 15 }));
        System.out.println("Matrix Chain: " + DynamicProgramming.matrixChainMultiplication(new int[] { 10, 30, 5, 60 }));
        System.out.println("Edit Distance BOOK/BACK: " + DynamicProgramming.editDistance("BOOK", "BACK"));
    }
    private void printBookList(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }
        for (Book book : books) {
            System.out.println(book + " | copies=" + library.availableCopies(book.id));
        }
    }
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException ex) {
                System.out.println("Enter a valid number.");
            }
        }
    }
}
