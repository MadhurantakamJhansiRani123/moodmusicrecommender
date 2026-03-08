package com.moodmusic;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        // Music library object
        MusicLibrary library = new MusicLibrary();

        // Main frame
        JFrame frame = new JFrame("🎵 Telugu Music Recommender 🎵");
        frame.setSize(600, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null); // Center the window

        // Main panel with padding and background color
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(245, 245, 245)); // light grey

        // Title label
        JLabel title = new JLabel("Select your mood to get song suggestions");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        mainPanel.add(title, BorderLayout.NORTH);

        // Mood buttons panel
        JPanel moodPanel = new JPanel();
        moodPanel.setLayout(new GridLayout(0, 2, 20, 20)); // 2 columns, spacing
        moodPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        moodPanel.setBackground(new Color(245, 245, 245));

        Set<String> moods = library.getMoods();

        // Color palette for buttons
        Color[] colors = {new Color(255, 204, 0), new Color(102, 204, 255), 
                          new Color(255, 102, 102), new Color(153, 255, 153),
                          new Color(255, 153, 204), new Color(204, 153, 255)};
        int colorIndex = 0;

        for (String mood : moods) {
            JButton btn = new JButton(mood.substring(0,1).toUpperCase() + mood.substring(1));
            btn.setFont(new Font("Arial", Font.BOLD, 16));
            btn.setBackground(colors[colorIndex % colors.length]);
            btn.setForeground(Color.BLACK);
            btn.setFocusPainted(false);
            colorIndex++;

            // On click, show recommendations
            btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    ArrayList<Song> recommended = library.recommendSongs(mood);
                    StringBuilder sb = new StringBuilder();

                    if (recommended.isEmpty()) {
                        sb.append("No songs found for ").append(mood);
                    } else {
                        sb.append("Recommended songs for ").append(mood).append(":\n\n");
                        for (Song s : recommended) {
                            sb.append("- ").append(s.name).append("\n");
                        }
                    }

                    JOptionPane.showMessageDialog(frame, sb.toString(), "🎶 Recommendations", JOptionPane.INFORMATION_MESSAGE);
                }
            });

            moodPanel.add(btn);
        }

        mainPanel.add(moodPanel, BorderLayout.CENTER);

        // Add new song button at bottom
        JButton addBtn = new JButton("➕ Add New Song");
        addBtn.setFont(new Font("Arial", Font.BOLD, 16));
        addBtn.setBackground(new Color(255, 153, 51));
        addBtn.setForeground(Color.BLACK);
        addBtn.setFocusPainted(false);
        addBtn.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = JOptionPane.showInputDialog("Enter song name:");
                String mood = JOptionPane.showInputDialog("Enter mood:");
                if (name != null && mood != null && !name.isEmpty() && !mood.isEmpty()) {
                    library.addSong(name, mood.toLowerCase());
                    JOptionPane.showMessageDialog(frame, "Song added successfully! Restart app to see new mood button.");
                }
            }
        });

        JPanel bottomPanel = new JPanel();
        		bottomPanel.setBackground(new Color(245, 245, 245));
        bottomPanel.add(addBtn);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        frame.add(mainPanel);
        frame.setVisible(true);
    }
}