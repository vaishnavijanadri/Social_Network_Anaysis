
package com.socialnetwork.database;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.socialnetwork.model.User;

public class UserDAO {

    public List<User> getAllUsers() {

        List<User> users = new ArrayList<>();

        String sql = "SELECT * FROM users";

        try (
            Connection con = DBConnection.getConnection();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql)
        ) {

            while (rs.next()) {

                int id = rs.getInt("user_id");
                String name = rs.getString("username");

                users.add(new User(id, name));
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving users!");
            e.printStackTrace();
        }

        return users;
    }

    public boolean addUser(String username) {

        String sql =
            "INSERT INTO users (username) VALUES (?)";

        try (
            Connection con = DBConnection.getConnection();
            java.sql.PreparedStatement ps =
                con.prepareStatement(sql)
        ) {

            ps.setString(1, username);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteUser(int userId) {

        String sql =
            "DELETE FROM users WHERE user_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            java.sql.PreparedStatement ps =
                con.prepareStatement(sql)
        ) {

            ps.setInt(1, userId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }
}
