
package com.socialnetwork.ui;

import java.util.List;

import com.socialnetwork.database.UserDAO;
import com.socialnetwork.model.User;

public class TestUsers {

    public static void main(String[] args) {

        UserDAO dao = new UserDAO();

        System.out.println("=== SOCIAL NETWORK USERS ===");

        List<User> users = dao.getAllUsers();

        for (User user : users) {
            System.out.println(user);
        }

        System.out.println("Total users: " + users.size());
    }
}
