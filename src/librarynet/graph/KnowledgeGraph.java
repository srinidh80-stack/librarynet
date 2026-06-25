package librarynet.graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;

public class KnowledgeGraph {
    private final Map<String, List<Edge>> adjacency = new HashMap<>();

    public void addTopic(String topic) {
        adjacency.putIfAbsent(topic, new ArrayList<>());
    }

    public void addEdge(String from, String to, int weight) {
        addTopic(from);
        addTopic(to);
        adjacency.get(from).add(new Edge(from, to, weight));
    }

    public List<String> bfs(String start) {
        List<String> order = new ArrayList<>();
        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        queue.add(start);
        visited.add(start);
        while (!queue.isEmpty()) {
            String current = queue.poll();
            order.add(current);
            for (Edge edge : adjacency.getOrDefault(current, Collections.emptyList())) {
                if (visited.add(edge.to)) {
                    queue.add(edge.to);
                }
            }
        }
        return order;
    }

    public List<String> dfs(String start) {
        List<String> order = new ArrayList<>();
        dfs(start, new HashSet<>(), order);
        return order;
    }

    public int connectedComponents() {
        Set<String> visited = new HashSet<>();
        int count = 0;
        for (String node : adjacency.keySet()) {
            if (!visited.contains(node)) {
                count++;
                markUndirected(node, visited);
            }
        }
        return count;
    }

    public boolean hasCycle() {
        Set<String> visited = new HashSet<>();
        Set<String> stack = new HashSet<>();
        for (String node : adjacency.keySet()) {
            if (cycleDfs(node, visited, stack)) {
                return true;
            }
        }
        return false;
    }

    public int primMstCost() {
        if (adjacency.isEmpty()) {
            return 0;
        }
        String start = adjacency.keySet().iterator().next();
        Set<String> visited = new HashSet<>();
        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(e -> e.weight));
        visited.add(start);
        pq.addAll(adjacency.get(start));
        int cost = 0;
        while (!pq.isEmpty() && visited.size() < adjacency.size()) {
            Edge edge = pq.poll();
            if (visited.add(edge.to)) {
                cost += edge.weight;
                pq.addAll(adjacency.get(edge.to));
            }
        }
        return cost;
    }

    public int kruskalMstCost() {
        List<Edge> edges = allEdges();
        edges.sort(Comparator.comparingInt(e -> e.weight));
        UnionFind unionFind = new UnionFind(adjacency.keySet());
        int cost = 0;
        for (Edge edge : edges) {
            if (unionFind.union(edge.from, edge.to)) {
                cost += edge.weight;
            }
        }
        return cost;
    }

    public GraphPath dijkstra(String start, String end) {
        Map<String, Integer> distance = initDistance(start);
        Map<String, String> parent = new HashMap<>();
        PriorityQueue<NodeDistance> pq = new PriorityQueue<>(Comparator.comparingInt(n -> n.distance));
        pq.add(new NodeDistance(start, 0));
        while (!pq.isEmpty()) {
            NodeDistance current = pq.poll();
            if (current.distance > distance.get(current.node)) {
                continue;
            }
            for (Edge edge : adjacency.getOrDefault(current.node, Collections.emptyList())) {
                int candidate = distance.get(current.node) + edge.weight;
                if (candidate < distance.get(edge.to)) {
                    distance.put(edge.to, candidate);
                    parent.put(edge.to, current.node);
                    pq.add(new NodeDistance(edge.to, candidate));
                }
            }
        }
        return new GraphPath(distance.getOrDefault(end, Integer.MAX_VALUE / 4), buildPath(parent, start, end));
    }

    public String bellmanFord(String start, String end) {
        Map<String, Integer> distance = initDistance(start);
        List<Edge> edges = allEdges();
        for (int i = 0; i < adjacency.size() - 1; i++) {
            for (Edge edge : edges) {
                if (distance.get(edge.from) + edge.weight < distance.get(edge.to)) {
                    distance.put(edge.to, distance.get(edge.from) + edge.weight);
                }
            }
        }
        return distance.getOrDefault(end, Integer.MAX_VALUE / 4) >= Integer.MAX_VALUE / 8
                ? "unreachable"
                : String.valueOf(distance.get(end));
    }

    public int[][] floydWarshall(List<String> orderedNodes) {
        orderedNodes.clear();
        orderedNodes.addAll(adjacency.keySet());
        Collections.sort(orderedNodes);
        int n = orderedNodes.size();
        int[][] dist = new int[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], 9999);
            dist[i][i] = 0;
        }
        for (int i = 0; i < n; i++) {
            for (Edge edge : adjacency.get(orderedNodes.get(i))) {
                int j = orderedNodes.indexOf(edge.to);
                dist[i][j] = Math.min(dist[i][j], edge.weight);
            }
        }
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                }
            }
        }
        return dist;
    }

    public List<String> topologicalSort() {
        Map<String, Integer> indegree = new HashMap<>();
        for (String node : adjacency.keySet()) {
            indegree.putIfAbsent(node, 0);
            for (Edge edge : adjacency.get(node)) {
                indegree.put(edge.to, indegree.getOrDefault(edge.to, 0) + 1);
            }
        }
        Queue<String> queue = new ArrayDeque<>();
        for (Map.Entry<String, Integer> entry : indegree.entrySet()) {
            if (entry.getValue() == 0) {
                queue.add(entry.getKey());
            }
        }
        List<String> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            String node = queue.poll();
            order.add(node);
            for (Edge edge : adjacency.getOrDefault(node, Collections.emptyList())) {
                indegree.put(edge.to, indegree.get(edge.to) - 1);
                if (indegree.get(edge.to) == 0) {
                    queue.add(edge.to);
                }
            }
        }
        return order.size() == adjacency.size() ? order : Collections.singletonList("Cycle found");
    }

    public List<List<String>> stronglyConnectedComponents() {
        List<String> order = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        for (String node : adjacency.keySet()) {
            finishOrder(node, visited, order);
        }
        Map<String, List<String>> reversed = reverseGraph();
        Collections.reverse(order);
        visited.clear();
        List<List<String>> components = new ArrayList<>();
        for (String node : order) {
            if (!visited.contains(node)) {
                List<String> component = new ArrayList<>();
                reverseDfs(node, reversed, visited, component);
                components.add(component);
            }
        }
        return components;
    }

    private void dfs(String node, Set<String> visited, List<String> order) {
        if (!visited.add(node)) {
            return;
        }
        order.add(node);
        for (Edge edge : adjacency.getOrDefault(node, Collections.emptyList())) {
            dfs(edge.to, visited, order);
        }
    }

    private void markUndirected(String node, Set<String> visited) {
        if (!visited.add(node)) {
            return;
        }
        for (Edge edge : adjacency.getOrDefault(node, Collections.emptyList())) {
            markUndirected(edge.to, visited);
        }
        for (Edge edge : allEdges()) {
            if (edge.to.equals(node)) {
                markUndirected(edge.from, visited);
            }
        }
    }

    private boolean cycleDfs(String node, Set<String> visited, Set<String> stack) {
        if (stack.contains(node)) {
            return true;
        }
        if (visited.contains(node)) {
            return false;
        }
        visited.add(node);
        stack.add(node);
        for (Edge edge : adjacency.getOrDefault(node, Collections.emptyList())) {
            if (cycleDfs(edge.to, visited, stack)) {
                return true;
            }
        }
        stack.remove(node);
        return false;
    }

    private List<Edge> allEdges() {
        List<Edge> edges = new ArrayList<>();
        for (List<Edge> list : adjacency.values()) {
            edges.addAll(list);
        }
        return edges;
    }

    private Map<String, Integer> initDistance(String start) {
        Map<String, Integer> distance = new HashMap<>();
        for (String node : adjacency.keySet()) {
            distance.put(node, Integer.MAX_VALUE / 4);
        }
        distance.put(start, 0);
        return distance;
    }

    private List<String> buildPath(Map<String, String> parent, String start, String end) {
        if (!start.equals(end) && !parent.containsKey(end)) {
            return Collections.emptyList();
        }
        List<String> path = new ArrayList<>();
        String current = end;
        while (current != null) {
            path.add(current);
            if (current.equals(start)) {
                break;
            }
            current = parent.get(current);
        }
        Collections.reverse(path);
        return path;
    }

    private void finishOrder(String node, Set<String> visited, List<String> order) {
        if (!visited.add(node)) {
            return;
        }
        for (Edge edge : adjacency.getOrDefault(node, Collections.emptyList())) {
            finishOrder(edge.to, visited, order);
        }
        order.add(node);
    }

    private Map<String, List<String>> reverseGraph() {
        Map<String, List<String>> reversed = new HashMap<>();
        for (String node : adjacency.keySet()) {
            reversed.putIfAbsent(node, new ArrayList<>());
        }
        for (Edge edge : allEdges()) {
            reversed.get(edge.to).add(edge.from);
        }
        return reversed;
    }

    private void reverseDfs(String node, Map<String, List<String>> reversed, Set<String> visited, List<String> component) {
        if (!visited.add(node)) {
            return;
        }
        component.add(node);
        for (String next : reversed.getOrDefault(node, Collections.emptyList())) {
            reverseDfs(next, reversed, visited, component);
        }
    }
}
