
package com.socialnetwork.ui;

import javax.swing.*;
import java.awt.*;
import java.util.List;

import com.socialnetwork.database.FriendshipDAO;
import com.socialnetwork.model.Friendship;

public class FriendshipManagementUI extends JFrame {

    private JTextArea outputArea;
    private FriendshipDAO friendshipDAO = new FriendshipDAO();

    public FriendshipManagementUI() {

        setTitle("Manage Friendships");
        setSize(650, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel heading = new JLabel(
                "FRIENDSHIP MANAGEMENT",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));
        add(heading, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();

        JButton addButton = new JButton("Add Friendship");
        JButton viewButton = new JButton("View Friendships");
        JButton deleteButton = new JButton("Delete Friendship");

        buttonPanel.add(addButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(deleteButton);

        add(buttonPanel, BorderLayout.NORTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Arial", Font.PLAIN, 16));

        // Give the output area enough space
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        addButton.addActionListener(e -> addFriendship());
        viewButton.addActionListener(e -> viewFriendships());
        deleteButton.addActionListener(e -> deleteFriendship());

        setVisible(true);
    }

    private void addFriendship() {

        try {
            String id1 = JOptionPane.showInputDialog(
                    this, "Enter first User ID:");

            if (id1 == null) return;

            String id2 = JOptionPane.showInputDialog(
                    this, "Enter second User ID:");

            if (id2 == null) return;

            int user1 = Integer.parseInt(id1);
            int user2 = Integer.parseInt(id2);

            friendshipDAO.addFriendship(user1, user2);

            JOptionPane.showMessageDialog(
                    this, "Friendship added successfully!");

            viewFriendships();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this, "Enter valid numeric User IDs.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this, "Error: " + ex.getMessage());
        }
    }

    private void viewFriendships() {

        try {
            List<Friendship> friendships =
                    friendshipDAO.getAllFriendships();

            outputArea.setText("FRIENDSHIP LIST\n\n");

            for (Friendship friendship : friendships) {
                outputArea.append(friendship.toString() + "\n");
            }

        } catch (Exception ex) {
            outputArea.setText("Error: " + ex.getMessage());
        }
    }

    private void deleteFriendship() {

        try {
            String id1 = JOptionPane.showInputDialog(
                    this, "Enter first User ID:");

            if (id1 == null) return;

            String id2 = JOptionPane.showInputDialog(
                    this, "Enter second User ID:");

            if (id2 == null) return;

            int user1 = Integer.parseInt(id1);
            int user2 = Integer.parseInt(id2);

            friendshipDAO.deleteFriendship(user1, user2);

            JOptionPane.showMessageDialog(
                    this, "Delete operation completed.");

            viewFriendships();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this, "Enter valid numeric User IDs.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this, "Error: " + ex.getMessage());
        }
    }
}
