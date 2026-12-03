
package com.socialnetwork.ui;

import java.util.List;

import com.socialnetwork.graph.Graph;
import com.socialnetwork.graph.GraphBuilder;
import com.socialnetwork.graph.GraphAlgorithms;

public class TestGraphAlgorithms {

    public static void main(String[] args) {

        try {

            GraphBuilder builder = new GraphBuilder();

            // Load graph from database
            Graph graph = builder.buildGraph();

            // BFS - Shortest Path
            System.out.println("===== BFS SHORTEST PATH =====");

            List<Integer> path =
                    GraphAlgorithms.bfs(graph, 1, 6);

            if (path.isEmpty()) {

                System.out.println("No path found!");

            } else {

                System.out.println("Shortest path: " + path);

                System.out.println(
                        "Number of connections: " + (path.size() - 1)
                );
            }

            // DFS - Network Traversal
            System.out.println("\n===== DFS TRAVERSAL =====");

            List<Integer> traversal =
                    GraphAlgorithms.dfs(graph, 1);

            System.out.println(
                    "DFS traversal: " + traversal
            );

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
