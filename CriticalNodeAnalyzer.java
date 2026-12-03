
package com.socialnetwork.analysis;

import java.util.*;

import com.socialnetwork.graph.Graph;

public class CriticalNodeAnalyzer {

    private static int timer;

    public static Set<Integer> findArticulationPoints(
            Graph graph) {

        Map<Integer, Set<Integer>> adjacency =
                graph.getAdjacencyList();

        Set<Integer> articulationPoints =
                new LinkedHashSet<>();

        Map<Integer, Integer> discovery = new HashMap<>();
        Map<Integer, Integer> low = new HashMap<>();
        Map<Integer, Integer> parent = new HashMap<>();

        Set<Integer> visited = new HashSet<>();

        timer = 0;

        for (int user : adjacency.keySet()) {

            if (!visited.contains(user)) {

                dfs(user, adjacency, visited,
                    discovery, low, parent,
                    articulationPoints);
            }
        }

        return articulationPoints;
    }

    private static void dfs(
            int u,
            Map<Integer, Set<Integer>> adjacency,
            Set<Integer> visited,
            Map<Integer, Integer> discovery,
            Map<Integer, Integer> low,
            Map<Integer, Integer> parent,
            Set<Integer> articulationPoints) {

        visited.add(u);

        discovery.put(u, ++timer);
        low.put(u, discovery.get(u));

        int children = 0;

        for (int v : adjacency.get(u)) {

            if (!visited.contains(v)) {

                children++;

                parent.put(v, u);

                dfs(v, adjacency, visited,
                    discovery, low, parent,
                    articulationPoints);

                low.put(u, Math.min(
                    low.get(u), low.get(v)));

                // Non-root articulation point
                if (!parent.containsKey(u) &&
                    children > 1) {

                    articulationPoints.add(u);
                }

                if (parent.containsKey(u) &&
                    low.get(v) >= discovery.get(u)) {

                    articulationPoints.add(u);
                }

            } else if (parent.getOrDefault(u, -1) != v) {

                low.put(u, Math.min(
                    low.get(u), discovery.get(v)));
            }
        }
    }

    public static void displayCriticalNodes(Graph graph) {

        Set<Integer> points =
                findArticulationPoints(graph);

        System.out.println("\n===== CRITICAL NODE ANALYSIS =====");

        if (points.isEmpty()) {
            System.out.println(
                "No articulation points found.");
        } else {
            System.out.println(
                "Critical Users: " + points);
        }
    }
}
