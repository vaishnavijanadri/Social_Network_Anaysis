
package com.socialnetwork.ui;

import javax.swing.*;
import java.awt.*;
import java.util.List;

import com.socialnetwork.graph.Graph;
import com.socialnetwork.graph.GraphBuilder;
import com.socialnetwork.graph.GraphAlgorithms;

public class BFSManagementUI extends JFrame {

    private JTextField startField;
    private JTextField endField;
    private JTextArea outputArea;

    public BFSManagementUI() {

        setTitle("BFS - Shortest Path");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel heading = new JLabel(
                "FIND SHORTEST FRIENDSHIP PATH",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 20));
        add(heading, BorderLayout.NORTH);

        JPanel inputPanel = new JPanel();

        startField = new JTextField(5);
        endField = new JTextField(5);

        JButton searchButton = new JButton("Find Shortest Path");

        inputPanel.add(new JLabel("Start User ID:"));
        inputPanel.add(startField);
        inputPanel.add(new JLabel("Destination User ID:"));
        inputPanel.add(endField);
        inputPanel.add(searchButton);

        add(inputPanel, BorderLayout.NORTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);

       

        // Give output area enough space
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        searchButton.addActionListener(e -> findPath());

        setVisible(true);
    }

    private void findPath() {

        try {
            int start = Integer.parseInt(startField.getText().trim());
            int end = Integer.parseInt(endField.getText().trim());

            GraphBuilder builder = new GraphBuilder();
            Graph graph = builder.buildGraph();

            GraphAlgorithms algorithms = new GraphAlgorithms();

            List<Integer> path =
                    algorithms.bfs(graph, start, end);

            if (path.isEmpty()) {
                outputArea.setText(
                        "No connection found between these users."
                );
            } else {
                outputArea.setText(
                        "SHORTEST FRIENDSHIP PATH\n\n"
                        + path
                        + "\n\nNumber of connections: "
                        + (path.size() - 1)
                );
            }

        } catch (NumberFormatException ex) {
            outputArea.setText("Please enter valid numeric User IDs.");
        } catch (Exception ex) {
            outputArea.setText("Error: " + ex.getMessage());
        }
    }
}
