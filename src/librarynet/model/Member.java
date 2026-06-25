package librarynet.model;

public class Member {
    public final int id;
    public final String name;

    public Member(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return id + "-" + name;
    }
}
