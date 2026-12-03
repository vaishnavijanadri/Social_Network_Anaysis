
package com.socialnetwork.graph;

import java.util.*;

public class Graph {

    // Adjacency List representation
    private Map<Integer, Set<Integer>> adjacencyList;

    public Graph() {
        adjacencyList = new LinkedHashMap<>();
    }

    // Add a user as a vertex
    public void addVertex(int userId) {
        adjacencyList.putIfAbsent(
            userId, new LinkedHashSet<>());
    }

    // Add friendship as an undirected edge
    public void addEdge(int user1, int user2) {

        if (!adjacencyList.containsKey(user1) ||
            !adjacencyList.containsKey(user2)) {

            System.out.println("Invalid user connection!");
            return;
        }

        if (user1 == user2) {
            System.out.println("Self-connections are not allowed!");
            return;
        }

        adjacencyList.get(user1).add(user2);
        adjacencyList.get(user2).add(user1);
    }

    // Get the complete graph
    public Map<Integer, Set<Integer>> getAdjacencyList() {
        return adjacencyList;
    }

    // Display graph
    public void displayGraph() {

        System.out.println("\n===== NETWORK GRAPH =====");

        for (Map.Entry<Integer, Set<Integer>> entry
                : adjacencyList.entrySet()) {

            System.out.println(
                "User " + entry.getKey()
                + " -> " + entry.getValue());
        }
    }

    // Total vertices
    public int getVertexCount() {
        return adjacencyList.size();
    }

    // Total edges
    public int getEdgeCount() {

        int total = 0;

        for (Set<Integer> friends : adjacencyList.values()) {
            total += friends.size();
        }

        return total / 2;
    }
}
