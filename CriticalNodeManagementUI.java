
package com.socialnetwork.ui;

import javax.swing.*;
import java.awt.*;
import java.util.Set;

import com.socialnetwork.graph.Graph;
import com.socialnetwork.graph.GraphBuilder;
import com.socialnetwork.analysis.CriticalNodeAnalyzer;

public class CriticalNodeManagementUI extends JFrame {

    private JTextArea outputArea;

    public CriticalNodeManagementUI() {

        setTitle("Critical Node Detection");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel(
                "CRITICAL NODE DETECTION",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBorder(
                BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );

        JButton analyzeButton = new JButton("Find Critical Nodes");

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(heading, BorderLayout.NORTH);
        topPanel.add(analyzeButton, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Arial", Font.PLAIN, 16));
        outputArea.setMargin(new Insets(10, 10, 10, 10));

        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        analyzeButton.addActionListener(e -> findCriticalNodes());

        setVisible(true);
    }

    private void findCriticalNodes() {

        try {

            GraphBuilder builder = new GraphBuilder();
            Graph graph = builder.buildGraph();

            CriticalNodeAnalyzer analyzer =
                    new CriticalNodeAnalyzer();

            Set<Integer> criticalNodes =
                    analyzer.findArticulationPoints(graph);

            outputArea.setText("CRITICAL NODE ANALYSIS\n\n");

            if (criticalNodes.isEmpty()) {

                outputArea.append(
                        "No critical nodes found.\n"
                        + "Removing any single user will not "
                        + "increase the number of connected components."
                );

            } else {

                outputArea.append(
                        "Total Critical Nodes: "
                        + criticalNodes.size() + "\n\n"
                );

                for (Integer userId : criticalNodes) {

                    outputArea.append(
                            "User " + userId
                            + " is a Critical Node.\n"
                    );
                }
            }

        } catch (Exception ex) {

            outputArea.setText(
                    "Error: " + ex.getMessage()
            );
        }
    }
}
