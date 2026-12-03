
package com.socialnetwork.ui;

import javax.swing.*;
import java.awt.*;
import com.socialnetwork.database.UserDAO;
import com.socialnetwork.model.User;
import java.util.List;

public class UserManagementUI extends JFrame {

    private JTextField usernameField;
    private JTextArea outputArea;
    private UserDAO userDAO = new UserDAO();

    public UserManagementUI() {

        setTitle("Manage Users");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel heading = new JLabel("USER MANAGEMENT",
                SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        add(heading, BorderLayout.NORTH);

        JPanel topPanel = new JPanel();

        usernameField = new JTextField(15);

        JButton addButton = new JButton("Add User");
        JButton viewButton = new JButton("View Users");
        JButton deleteButton = new JButton("Delete User");

        topPanel.add(new JLabel("Username:"));
        topPanel.add(usernameField);
        topPanel.add(addButton);
        topPanel.add(viewButton);
        topPanel.add(deleteButton);

        add(topPanel, BorderLayout.NORTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Arial", Font.PLAIN, 16));

        JScrollPane scrollPane = new JScrollPane(outputArea);
        add(scrollPane, BorderLayout.CENTER);

        addButton.addActionListener(e -> addUser());
        viewButton.addActionListener(e -> viewUsers());
        deleteButton.addActionListener(e -> deleteUser());

        setVisible(true);
    }

    private void addUser() {
        String username = usernameField.getText().trim();

        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a username.");
            return;
        }

        try {
            userDAO.addUser(username);
            JOptionPane.showMessageDialog(this,
                    "User added successfully!");
            usernameField.setText("");
            viewUsers();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error: " + ex.getMessage());
        }
    }

    private void viewUsers() {
        try {
            List<User> users = userDAO.getAllUsers();
            outputArea.setText("USER LIST\n\n");

            for (User user : users) {
                outputArea.append(user.toString() + "\n");
            }
        } catch (Exception ex) {
            outputArea.setText("Error: " + ex.getMessage());
        }
    }

    private void deleteUser() {
        String id = JOptionPane.showInputDialog(this,
                "Enter User ID to delete:");

        if (id == null) return;

        try {
            int userId = Integer.parseInt(id);
            userDAO.deleteUser(userId);
            JOptionPane.showMessageDialog(this,
                    "Delete operation completed.");
            viewUsers();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid numeric ID.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error: " + ex.getMessage());
        }
    }
}
