
package com.socialnetwork.ui;

import com.socialnetwork.graph.Graph;
import com.socialnetwork.graph.GraphBuilder;
import com.socialnetwork.analysis.CommunityAnalyzer;

public class TestCommunities {

    public static void main(String[] args) {

        try {
            GraphBuilder builder = new GraphBuilder();

            Graph graph = builder.buildGraph();

            CommunityAnalyzer.displayCommunities(graph);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
