
package com.socialnetwork.analysis;

import java.util.*;

import com.socialnetwork.graph.Graph;

public class NetworkAnalyzer {

    // Calculate degree centrality
    public static Map<Integer, Double> calculateDegreeCentrality(
            Graph graph) {

        Map<Integer, Double> centrality = new LinkedHashMap<>();

        Map<Integer, Set<Integer>> adjacency =
                graph.getAdjacencyList();

        int totalUsers = graph.getVertexCount();

        for (int user : adjacency.keySet()) {

            int degree = adjacency.get(user).size();

            double score = 0;

            if (totalUsers > 1) {
                score = (double) degree / (totalUsers - 1);
            }

            centrality.put(user, score);
        }

        return centrality;
    }

    // Find most influential user(s)
    public static void findInfluencers(Graph graph) {

        Map<Integer, Set<Integer>> adjacency =
                graph.getAdjacencyList();

        if (adjacency.isEmpty()) {
            System.out.println("Network is empty!");
            return;
        }

        int maxDegree = -1;

        for (int user : adjacency.keySet()) {

            int degree = adjacency.get(user).size();

            if (degree > maxDegree) {
                maxDegree = degree;
            }
        }

        System.out.println("\n===== MOST INFLUENTIAL USERS =====");

        for (int user : adjacency.keySet()) {

            int degree = adjacency.get(user).size();

            if (degree == maxDegree) {

                System.out.println(
                    "User ID: " + user);

                System.out.println(
                    "Connections: " + degree);
            }
        }
    }

    // Display all centrality scores
    public static void displayCentrality(Graph graph) {

        Map<Integer, Double> scores =
                calculateDegreeCentrality(graph);

        System.out.println("\n===== DEGREE CENTRALITY =====");

        for (Map.Entry<Integer, Double> entry
                : scores.entrySet()) {

            System.out.printf(
                "User %d : %.3f%n",
                entry.getKey(),
                entry.getValue()
            );
        }
    }
}
