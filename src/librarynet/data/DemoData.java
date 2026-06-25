package librarynet.data;

import java.util.Arrays;
import java.util.List;

import librarynet.graph.KnowledgeGraph;
import librarynet.model.Book;
import librarynet.model.Member;

public class DemoData {
    public final List<Book> books;
    public final List<Member> members;
    public final int[] monthlyBorrowing;
    public final KnowledgeGraph graph;

    private DemoData(List<Book> books, List<Member> members, int[] monthlyBorrowing, KnowledgeGraph graph) {
        this.books = books;
        this.members = members;
        this.monthlyBorrowing = monthlyBorrowing;
        this.graph = graph;
    }

    public static DemoData create() {
        List<Book> books = Arrays.asList(
                new Book(105, "Algorithms Unlocked", "Cormen", "Algorithms", 2013, 91, 48),
                new Book(108, "Database System Concepts", "Silberschatz", "Databases", 2019, 88, 42),
                new Book(101, "Data Structures in Java", "Goodrich", "Data Structures", 2014, 95, 53),
                new Book(116, "Artificial Intelligence", "Russell", "AI", 2021, 97, 67),
                new Book(112, "Computer Networks", "Tanenbaum", "Networks", 2010, 82, 31),
                new Book(121, "Operating System Concepts", "Galvin", "Operating Systems", 2018, 90, 39),
                new Book(119, "Information Retrieval", "Manning", "Search", 2008, 86, 44));
        List<Member> members = Arrays.asList(new Member(1, "Srinidh"), new Member(2, "Pramith"), new Member(3, "Praneeth"));
        int[] monthly = { 18, 25, 27, 21, 34, 38, 31, 44, 40, 36, 49, 55 };

        KnowledgeGraph graph = new KnowledgeGraph();
        graph.addEdge("Data Structures", "Algorithms", 4);
        graph.addEdge("Algorithms", "AI", 7);
        graph.addEdge("Algorithms", "Databases", 5);
        graph.addEdge("Databases", "Information Retrieval", 3);
        graph.addEdge("Information Retrieval", "AI", 2);
        graph.addEdge("Operating Systems", "Computer Networks", 4);
        graph.addEdge("Computer Networks", "Databases", 6);
        graph.addEdge("AI", "Data Structures", 9);
        return new DemoData(books, members, monthly, graph);
    }
}
