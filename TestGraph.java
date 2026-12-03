
package com.socialnetwork.ui;

import com.socialnetwork.graph.Graph;
import com.socialnetwork.graph.GraphBuilder;

public class TestGraph {

    public static void main(String[] args) {

        try {
            GraphBuilder builder = new GraphBuilder();

            // Build graph from database
            Graph graph = builder.buildGraph();

            // Display network
            graph.displayGraph();

            // Display network statistics
            System.out.println("\n===== NETWORK STATISTICS =====");

            System.out.println(
                "Total Users: " + graph.getVertexCount()
            );

            System.out.println(
                "Total Friendships: " + graph.getEdgeCount()
            );

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
