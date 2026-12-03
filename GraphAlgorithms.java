
package com.socialnetwork.graph;

import java.util.*;

public class GraphAlgorithms {

    // BFS - Shortest Path
    public static List<Integer> bfs(
            Graph graph, int start, int end) {

        Map<Integer, Set<Integer>> adjacency =
                graph.getAdjacencyList();

        List<Integer> path = new ArrayList<>();

        if (!adjacency.containsKey(start) ||
            !adjacency.containsKey(end)) {
            return path;
        }

        Queue<Integer> queue = new LinkedList<>();

        Map<Integer, Integer> parent = new HashMap<>();

        queue.add(start);
        parent.put(start, -1);

        while (!queue.isEmpty()) {

            int current = queue.poll();

            if (current == end) {
                break;
            }

            for (int neighbor : adjacency.get(current)) {

                if (!parent.containsKey(neighbor)) {

                    parent.put(neighbor, current);

                    queue.add(neighbor);
                }
            }
        }

        // Check whether destination was reached
        if (!parent.containsKey(end)) {
            return path;
        }

        // Reconstruct shortest path
        int current = end;

        while (current != -1) {

            path.add(current);

            current = parent.get(current);
        }

        Collections.reverse(path);

        return path;
    }

    // DFS - Network Traversal
    public static List<Integer> dfs(
            Graph graph, int start) {

        Map<Integer, Set<Integer>> adjacency =
                graph.getAdjacencyList();

        List<Integer> traversal = new ArrayList<>();

        if (!adjacency.containsKey(start)) {
            return traversal;
        }

        Set<Integer> visited = new LinkedHashSet<>();

        dfsHelper(start, adjacency, visited, traversal);

        return traversal;
    }

    private static void dfsHelper(
            int current,
            Map<Integer, Set<Integer>> adjacency,
            Set<Integer> visited,
            List<Integer> traversal) {

        visited.add(current);

        traversal.add(current);

        for (int neighbor : adjacency.get(current)) {

            if (!visited.contains(neighbor)) {

                dfsHelper(
                    neighbor, adjacency, visited, traversal);
            }
        }
    }
}
