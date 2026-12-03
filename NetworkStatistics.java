
package com.socialnetwork.analysis;

import com.socialnetwork.graph.Graph;

public class NetworkStatistics {

    public static void displayStatistics(Graph graph) {

        int vertices = graph.getVertexCount();
        int edges = graph.getEdgeCount();

        double averageDegree = 0;
        double density = 0;

        if (vertices > 0) {
            averageDegree = (2.0 * edges) / vertices;
        }

        if (vertices > 1) {
            density =
                (2.0 * edges) /
                (vertices * (vertices - 1.0));
        }

        System.out.println("\n===== NETWORK STATISTICS =====");

        System.out.println("Total Users: " + vertices);

        System.out.println("Total Friendships: " + edges);

        System.out.printf(
            "Average Degree: %.2f%n", averageDegree);

        System.out.printf(
            "Network Density: %.4f%n", density);

        System.out.printf(
            "Network Density Percentage: %.2f%%%n",
            density * 100);
    }
}
