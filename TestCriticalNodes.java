
package com.socialnetwork.ui;

import com.socialnetwork.graph.Graph;
import com.socialnetwork.graph.GraphBuilder;
import com.socialnetwork.analysis.CriticalNodeAnalyzer;

public class TestCriticalNodes {

    public static void main(String[] args) {

        try {
            GraphBuilder builder = new GraphBuilder();

            Graph graph = builder.buildGraph();

            CriticalNodeAnalyzer.displayCriticalNodes(graph);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
