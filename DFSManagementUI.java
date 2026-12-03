
package com.socialnetwork.ui;

import javax.swing.*;
import java.awt.*;
import java.util.List;

import com.socialnetwork.graph.Graph;
import com.socialnetwork.graph.GraphBuilder;
import com.socialnetwork.graph.GraphAlgorithms;

public class DFSManagementUI extends JFrame {

    private JTextField startField;
    private JTextArea outputArea;

    public DFSManagementUI() {

        // Window settings
        setTitle("DFS - Network Traversal");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Heading
        JLabel heading = new JLabel(
                "DEPTH FIRST SEARCH",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBorder(
                BorderFactory.createEmptyBorder(15, 10, 10, 10)
        );

        // Input panel
        JPanel inputPanel = new JPanel();

        startField = new JTextField(8);
        JButton searchButton = new JButton("Start DFS");

        inputPanel.add(new JLabel("Starting User ID:"));
        inputPanel.add(startField);
        inputPanel.add(searchButton);

        // Top panel containing heading and input
        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(heading, BorderLayout.NORTH);
        topPanel.add(inputPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        // Output area
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Arial", Font.PLAIN, 16));
        outputArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(outputArea);

        add(scrollPane, BorderLayout.CENTER);

        // Button action
        searchButton.addActionListener(e -> performDFS());

        setVisible(true);
    }

    private void performDFS() {

        try {

            String input = startField.getText().trim();

            if (input.isEmpty()) {
                outputArea.setText("Please enter a Starting User ID.");
                return;
            }

            int start = Integer.parseInt(input);

            // Load graph from database
            GraphBuilder builder = new GraphBuilder();
            Graph graph = builder.buildGraph();

            // Validate user ID
            if (!graph.getAdjacencyList().containsKey(start)) {
                outputArea.setText("User ID does not exist.");
                return;
            }

            // Perform DFS
            GraphAlgorithms algorithms = new GraphAlgorithms();

            List<Integer> traversal = algorithms.dfs(graph, start);

            // Display result
            outputArea.setText(
                    "DFS NETWORK TRAVERSAL\n\n"
                    + "Starting User: " + start
                    + "\n\nTraversal Order:\n"
                    + traversal
                    + "\n\nUsers Visited: "
                    + traversal.size()
            );

        } catch (NumberFormatException ex) {

            outputArea.setText(
                    "Invalid input! Please enter a numeric User ID."
            );

        } catch (Exception ex) {

            outputArea.setText(
                    "Error: " + ex.getMessage()
            );
        }
    }
}
