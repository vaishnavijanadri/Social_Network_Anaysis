
package com.socialnetwork.ui;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Set;

import com.socialnetwork.graph.Graph;
import com.socialnetwork.graph.GraphBuilder;
import com.socialnetwork.analysis.CommunityAnalyzer;

public class CommunityManagementUI extends JFrame {

    private JTextArea outputArea;

    public CommunityManagementUI() {

        setTitle("Community Detection");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel(
                "SOCIAL NETWORK COMMUNITY DETECTION",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 20));
        heading.setBorder(
                BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );

        JButton analyzeButton = new JButton("Find Communities");

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(heading, BorderLayout.NORTH);
        topPanel.add(analyzeButton, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Arial", Font.PLAIN, 16));
        outputArea.setMargin(new Insets(10, 10, 10, 10));

        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        analyzeButton.addActionListener(e -> findCommunities());

        setVisible(true);
    }

    private void findCommunities() {

        try {

            GraphBuilder builder = new GraphBuilder();
            Graph graph = builder.buildGraph();

            CommunityAnalyzer analyzer = new CommunityAnalyzer();

            List<Set<Integer>> communities =
                    analyzer.findCommunities(graph);

            outputArea.setText("COMMUNITY DETECTION RESULTS\n\n");

            if (communities.isEmpty()) {
                outputArea.append("No users found.");
                return;
            }

            outputArea.append(
                    "Total Communities: " + communities.size() + "\n\n"
            );

            int count = 1;

            for (Set<Integer> community : communities) {

                outputArea.append(
                        "Community " + count + "\n"
                );

                outputArea.append(
                        "Members: " + community + "\n"
                );

                outputArea.append(
                        "Number of Members: "
                        + community.size() + "\n\n"
                );

                count++;
            }

        } catch (Exception ex) {

            outputArea.setText(
                    "Error: " + ex.getMessage()
            );
        }
    }
}
