
package com.socialnetwork.analysis;

import java.util.*;

import com.socialnetwork.graph.Graph;

public class CommunityAnalyzer {

    public static List<Set<Integer>> findCommunities(
            Graph graph) {

        List<Set<Integer>> communities = new ArrayList<>();

        Map<Integer, Set<Integer>> adjacency =
                graph.getAdjacencyList();

        Set<Integer> visited = new HashSet<>();

        for (int user : adjacency.keySet()) {

            if (!visited.contains(user)) {

                Set<Integer> community =
                        new LinkedHashSet<>();

                dfs(user, adjacency, visited, community);

                communities.add(community);
            }
        }

        return communities;
    }

    private static void dfs(
            int user,
            Map<Integer, Set<Integer>> adjacency,
            Set<Integer> visited,
            Set<Integer> community) {

        visited.add(user);
        community.add(user);

        for (int friend : adjacency.get(user)) {

            if (!visited.contains(friend)) {

                dfs(friend, adjacency, visited, community);
            }
        }
    }

    public static void displayCommunities(Graph graph) {

        List<Set<Integer>> communities =
                findCommunities(graph);

        System.out.println("\n===== NETWORK COMMUNITIES =====");

        for (int i = 0; i < communities.size(); i++) {

            System.out.println(
                "Group " + (i + 1) + ": "
                + communities.get(i));
        }

        System.out.println(
            "Total Groups: " + communities.size());
    }
}
