
package com.socialnetwork.ui;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import com.socialnetwork.graph.Graph;
import com.socialnetwork.graph.GraphBuilder;

public class GraphVisualizationUI extends JFrame {

    private Graph graph;

    public GraphVisualizationUI() {

        setTitle("Social Network Graph Visualization");
        setSize(800, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        try {
            GraphBuilder builder = new GraphBuilder();
            graph = builder.buildGraph();

            add(new GraphPanel());

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Unable to load graph: " + e.getMessage());
        }

        setVisible(true);
    }

    class GraphPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            if (graph == null) return;

            Map<Integer, Set<Integer>> adjacency =
                    graph.getAdjacencyList();

            int total = adjacency.size();

            if (total == 0) {
                g2.drawString("No users found.", 50, 50);
                return;
            }

            int centerX = getWidth() / 2;
            int centerY = getHeight() / 2;
            int radius = Math.min(getWidth(), getHeight()) / 2 - 80;

            Map<Integer, Point> positions = new LinkedHashMap<>();

            int index = 0;

            // Calculate node positions
            for (Integer id : adjacency.keySet()) {

                double angle = 2 * Math.PI * index / total;

                int x = centerX + (int) (radius * Math.cos(angle));
                int y = centerY + (int) (radius * Math.sin(angle));

                positions.put(id, new Point(x, y));
                index++;
            }

            // Draw friendship connections
            g2.setColor(Color.GRAY);
            g2.setStroke(new BasicStroke(2));

            for (Integer id : adjacency.keySet()) {

                for (Integer neighbor : adjacency.get(id)) {

                    if (id < neighbor) {

                        Point p1 = positions.get(id);
                        Point p2 = positions.get(neighbor);

                        if (p1 != null && p2 != null) {
                            g2.drawLine(
                                    p1.x, p1.y,
                                    p2.x, p2.y
                            );
                        }
                    }
                }
            }

            // Draw user nodes
            for (Integer id : positions.keySet()) {

                Point p = positions.get(id);

                g2.setColor(new Color(65, 130, 220));
                g2.fillOval(p.x - 25, p.y - 25, 50, 50);

                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Arial", Font.BOLD, 15));

                String label = String.valueOf(id);
                FontMetrics fm = g2.getFontMetrics();

                g2.drawString(label,
                        p.x - fm.stringWidth(label) / 2,
                        p.y + 5);
            }

            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.BOLD, 18));

            g2.drawString("SOCIAL NETWORK GRAPH", 20, 30);
        }
    }
}
