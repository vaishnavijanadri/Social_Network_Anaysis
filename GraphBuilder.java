
package com.socialnetwork.graph;

import java.util.List;

import com.socialnetwork.database.UserDAO;
import com.socialnetwork.database.FriendshipDAO;
import com.socialnetwork.model.User;
import com.socialnetwork.model.Friendship;

public class GraphBuilder {

    public Graph buildGraph() throws Exception {

        Graph graph = new Graph();

        UserDAO userDAO = new UserDAO();
        FriendshipDAO friendshipDAO = new FriendshipDAO();

        // Step 1: Load all users as vertices
        List<User> users = userDAO.getAllUsers();

        for (User user : users) {
            graph.addVertex(user.getUserId());
        }

        // Step 2: Load all friendships as edges
        List<Friendship> friendships =
                friendshipDAO.getAllFriendships();

        for (Friendship friendship : friendships) {

            graph.addEdge(
                    friendship.getUser1Id(),
                    friendship.getUser2Id()
            );
        }

        System.out.println("Graph created successfully!");
        System.out.println("Total Users: " + graph.getVertexCount());
        System.out.println("Total Friendships: " + graph.getEdgeCount());

        return graph;
    }
}
