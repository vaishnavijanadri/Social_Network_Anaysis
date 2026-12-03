
package com.socialnetwork.ui;

import com.socialnetwork.graph.Graph;
import com.socialnetwork.graph.GraphBuilder;
import com.socialnetwork.analysis.NetworkAnalyzer;

public class TestCentrality {

    public static void main(String[] args) {

        try {
            GraphBuilder builder = new GraphBuilder();

            Graph graph = builder.buildGraph();

            // Display centrality scores
            NetworkAnalyzer.displayCentrality(graph);

            // Find influential users
            NetworkAnalyzer.findInfluencers(graph);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
