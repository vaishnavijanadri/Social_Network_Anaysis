
package com.socialnetwork.ui;

import com.socialnetwork.graph.Graph;
import com.socialnetwork.graph.GraphBuilder;
import com.socialnetwork.analysis.NetworkStatistics;

public class TestStatistics {

    public static void main(String[] args) {

        try {

            GraphBuilder builder = new GraphBuilder();

            // Load graph from database
            Graph graph = builder.buildGraph();

            // Display network statistics
            NetworkStatistics.displayStatistics(graph);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
