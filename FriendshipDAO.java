
package com.socialnetwork.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.socialnetwork.model.Friendship;

public class FriendshipDAO {

    // 1. ADD FRIENDSHIP
    public void addFriendship(int user1, int user2)
            throws SQLException {

        // Check if both IDs are the same
        if (user1 == user2) {
            throw new IllegalArgumentException(
                    "A user cannot be friends with themselves."
            );
        }

        // Arrange IDs in ascending order
        int first = Math.min(user1, user2);
        int second = Math.max(user1, user2);

        String sql =
                "INSERT INTO friendships (user1_id, user2_id) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, first);
            ps.setInt(2, second);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Friendship added successfully!");
            }
        }
    }

    // 2. VIEW ALL FRIENDSHIPS
    public List<Friendship> getAllFriendships()
            throws SQLException {

        List<Friendship> friendships = new ArrayList<>();

        String sql =
                "SELECT user1_id, user2_id FROM friendships ORDER BY user1_id, user2_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                int user1 = rs.getInt("user1_id");
                int user2 = rs.getInt("user2_id");

                Friendship friendship =
                        new Friendship(user1, user2);

                friendships.add(friendship);
            }
        }

        return friendships;
    }

    // 3. DELETE FRIENDSHIP
    public void deleteFriendship(int user1, int user2)
            throws SQLException {

        if (user1 == user2) {
            throw new IllegalArgumentException(
                    "Invalid friendship IDs."
            );
        }

        int first = Math.min(user1, user2);
        int second = Math.max(user1, user2);

        String sql =
                "DELETE FROM friendships WHERE user1_id = ? AND user2_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, first);
            ps.setInt(2, second);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Friendship deleted successfully!");
            } else {
                System.out.println("Friendship not found!");
            }
        }
    }
}
