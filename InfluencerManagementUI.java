
package com.socialnetwork.ui;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

import com.socialnetwork.graph.Graph;
import com.socialnetwork.graph.GraphBuilder;
import com.socialnetwork.analysis.NetworkAnalyzer;

public class InfluencerManagementUI extends JFrame {

    private JTextArea outputArea;

    public InfluencerManagementUI() {

        setTitle("Influencer Detection");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel(
                "SOCIAL NETWORK INFLUENCER DETECTION",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 20));
        heading.setBorder(
                BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );

        JButton analyzeButton = new JButton("Find Influencers");

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(heading, BorderLayout.NORTH);
        topPanel.add(analyzeButton, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Arial", Font.PLAIN, 16));
        outputArea.setMargin(new Insets(10, 10, 10, 10));

        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        analyzeButton.addActionListener(e -> findInfluencers());

        setVisible(true);
    }

    private void findInfluencers() {

        try {

            GraphBuilder builder = new GraphBuilder();
            Graph graph = builder.buildGraph();

            NetworkAnalyzer analyzer = new NetworkAnalyzer();

            Map<Integer, Double> centrality =
                    analyzer.calculateDegreeCentrality(graph);

            outputArea.setText("INFLUENCER ANALYSIS\n\n");

            if (centrality.isEmpty()) {
                outputArea.append("No users found.");
                return;
            }

            double maximum = 0;

            for (double score : centrality.values()) {
                maximum = Math.max(maximum, score);
            }

            outputArea.append("USER DEGREE CENTRALITY\n\n");

            for (Map.Entry<Integer, Double> entry
                    : centrality.entrySet()) {

                outputArea.append(
                        "User " + entry.getKey()
                        + " : " + String.format("%.2f%%",
                                entry.getValue() * 100)
                        + "\n"
                );
            }

            outputArea.append("\nMOST INFLUENTIAL USER(S)\n\n");

            for (Map.Entry<Integer, Double> entry
                    : centrality.entrySet()) {

                if (Math.abs(entry.getValue() - maximum) < 0.000001) {

                    outputArea.append(
                            "User " + entry.getKey()
                            + " is an influential user.\n"
                    );
                }
            }

            outputArea.append(
                    "\nHighest Degree Centrality: "
                    + String.format("%.2f%%", maximum * 100)
            );

        } catch (Exception ex) {

            outputArea.setText(
                    "Error: " + ex.getMessage()
            );
        }
    }
}
