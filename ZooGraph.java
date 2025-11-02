import java.util.*;

/**
 * Milestone 5: Graph (Adjacency List) + BFS pathfinding.
 * Complexity of BFS: O(V + E)
 */
class ZooGraph {
    HashMap<String, LinkedList<String>> adjList = new HashMap<>();

    void addEnclosure(String name) {
        adjList.putIfAbsent(name, new LinkedList<>());
    }

    void addPath(String from, String to) {
        adjList.putIfAbsent(from, new LinkedList<>());
        adjList.putIfAbsent(to, new LinkedList<>());
        adjList.get(from).add(to);
        adjList.get(to).add(from);
    }

    /**
     * Returns a path from start to target using BFS, or empty list if none.
     */
    List<String> bfsPath(String start, String target) {
        Queue<String> q = new LinkedList<>();
        HashSet<String> visited = new HashSet<>();
        HashMap<String, String> parent = new HashMap<>();

        q.add(start);
        visited.add(start);

        while (!q.isEmpty()) {
            String node = q.poll();
            if (node.equals(target)) break;
            for (String neighbor : adjList.getOrDefault(node, new LinkedList<>())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    parent.put(neighbor, node);
                    q.add(neighbor);
                }
            }
        }

        // Reconstruct path
        LinkedList<String> path = new LinkedList<>();
        if (!visited.contains(target)) return path; // no path

        for (String at = target; at != null; at = parent.get(at)) {
            path.addFirst(at);
        }
        return path;
    }
}