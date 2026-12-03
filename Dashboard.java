
package com.socialnetwork.ui;


import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    public Dashboard() {

        setTitle("Social Network Analyzer");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Heading
        JLabel heading = new JLabel(
                "SOCIAL NETWORK ANALYZER",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setBorder(BorderFactory.createEmptyBorder(25, 10, 25, 10));

        add(heading, BorderLayout.NORTH);


     // Menu buttons
        JPanel panel = new JPanel(new GridLayout(0, 2, 20, 20));
     panel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

     String[] buttons = {
    		    "Manage Users",
    		    "Manage Friendships",
    		    "Display Network Graph",
    		    "BFS - Shortest Path",
    		    "DFS - Network Traversal",
    		    "Find Influencers",
    		    "Find Communities",
    		    "Critical Node Detection",
    		    "Network Statistics"
    		};
     for (String name : buttons) {

         JButton button = new JButton(name);
         button.setFont(new Font("Arial", Font.PLAIN, 16));

         if (name.equals("Manage Users")) {
             button.addActionListener(e -> new UserManagementUI());
         }
         if (name.equals("Manage Friendships")) {
        	    button.addActionListener(e -> new FriendshipManagementUI());
        	}
         if (name.equals("Display Network Graph")) {
        	    button.addActionListener(
        	        e -> new GraphVisualizationUI()
        	    );
        	}
         
         if (name.equals("BFS - Shortest Path")) {
        	    button.addActionListener(e -> new BFSManagementUI());
        	}
         
         if (name.equals("DFS - Network Traversal")) {
        	    button.addActionListener(e -> new DFSManagementUI());
        	}
         
         if (name.equals("Find Influencers")) {
        	    button.addActionListener(
        	        e -> new InfluencerManagementUI()
        	    );
        	}
         
         if (name.equals("Find Communities")) {
        	    button.addActionListener(
        	        e -> new CommunityManagementUI()
        	    );
        	}
         
         if (name.equals("Critical Node Detection")) {
        	    button.addActionListener(
        	        e -> new CriticalNodeManagementUI()
        	    );
        	}
         
         if (name.equals("Network Statistics")) {
        	    button.addActionListener(
        	        e -> new NetworkStatisticsUI()
        	    );
        	}
         

         panel.add(button);
     }

     add(panel, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Dashboard dashboard = new Dashboard();
            dashboard.setVisible(true);
        });
    }
}
