package librarynet.graph;

import java.util.List;

public class GraphPath {
    public final int distance;
    public final List<String> path;

    public GraphPath(int distance, List<String> path) {
        this.distance = distance;
        this.path = path;
    }

    @Override
    public String toString() {
        return path.isEmpty() ? "unreachable" : path + " distance=" + distance;
    }
}
