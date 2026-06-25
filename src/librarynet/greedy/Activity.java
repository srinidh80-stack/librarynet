package librarynet.greedy;

public class Activity {
    public final String name;
    public final int start;
    public final int finish;

    public Activity(String name, int start, int finish) {
        this.name = name;
        this.start = start;
        this.finish = finish;
    }

    @Override
    public String toString() {
        return name + " (" + start + "-" + finish + ")";
    }
}
