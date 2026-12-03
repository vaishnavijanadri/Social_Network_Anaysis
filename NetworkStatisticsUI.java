
package com.socialnetwork.ui;

import javax.swing.*;
import java.awt.*;

import com.socialnetwork.graph.Graph;
import com.socialnetwork.graph.GraphBuilder;

public class NetworkStatisticsUI extends JFrame {

    private JTextArea outputArea;

    public NetworkStatisticsUI() {

        setTitle("Network Statistics");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel(
                "SOCIAL NETWORK STATISTICS",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBorder(
                BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );

        JButton analyzeButton = new JButton("Calculate Statistics");

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(heading, BorderLayout.NORTH);
        topPanel.add(analyzeButton, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Arial", Font.PLAIN, 17));
        outputArea.setMargin(new Insets(15, 15, 15, 15));

        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        analyzeButton.addActionListener(e -> calculateStatistics());

        setVisible(true);
    }

    private void calculateStatistics() {

        try {

            GraphBuilder builder = new GraphBuilder();
            Graph graph = builder.buildGraph();

            int vertices = graph.getVertexCount();
            int edges = graph.getEdgeCount();

            double averageDegree = 0;
            double density = 0;

            if (vertices > 0) {
                averageDegree = (2.0 * edges) / vertices;
            }

            if (vertices > 1) {
                density = (2.0 * edges)
                        / (vertices * (vertices - 1));
            }

            outputArea.setText(
                    "NETWORK STATISTICS\n\n"
                    + "Total Users (Vertices): " + vertices
                    + "\nTotal Friendships (Edges): " + edges
                    + "\nAverage Degree: "
                    + String.format("%.2f", averageDegree)
                    + "\nNetwork Density: "
                    + String.format("%.4f", density)
                    + "\nNetwork Density Percentage: "
                    + String.format("%.2f%%", density * 100)
            );

        } catch (Exception ex) {

            outputArea.setText(
                    "Error: " + ex.getMessage()
            );
        }
    }
}
