package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagLayout;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import service.LeaderboardService;

public class LeaderboardUI extends JFrame {

    public LeaderboardUI(String username) {
        setTitle("Leaderboard");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setContentPane(new GradientPanel());
        setLayout(new GridBagLayout());

        JPanel card = new JPanel(new BorderLayout(20, 20));
        card.setPreferredSize(new Dimension(800, 480));
        card.setBackground(new Color(24, 26, 38));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 76, 98), 1),
                new EmptyBorder(25, 25, 25, 25)
        ));

        JLabel title = new JLabel(" Leaderboard", JLabel.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        card.add(title, BorderLayout.NORTH);

        String[] columns = {"Rank", "Username", "Category", "Score", "Played At"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        List<Object[]> data = LeaderboardService.getLeaderboard();

        int rank = 1;
        for (Object[] row : data) {
            model.addRow(new Object[]{
                    rank++,
                    row[0],
                    row[1],
                    row[2],
                    row[3]
            });
        }

        JTable table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 15));
        table.setRowHeight(30);
        table.setBackground(new Color(34, 38, 54));
        table.setForeground(Color.WHITE);
        table.setGridColor(new Color(70, 76, 98));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 15));
        table.getTableHeader().setBackground(new Color(52, 152, 219));
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(new Color(34, 38, 54));
        card.add(scrollPane, BorderLayout.CENTER);

        Object[] stats = LeaderboardService.getUserStats(username);
        JLabel statsLabel = new JLabel(
                "User: " + username
                        + "   |   Attempts: " + stats[0]
                        + "   |   Best Score: " + stats[1]
                        + "   |   Average Score: " + String.format("%.2f", stats[2]),
                JLabel.CENTER
        );
        statsLabel.setFont(new Font("Arial", Font.BOLD, 15));
        statsLabel.setForeground(new Color(220, 220, 230));

        JButton playAgainButton = createButton("Play Again");
        playAgainButton.addActionListener(e -> {
            dispose();
            new CategoryUI(username);
        });

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setOpaque(false);
        bottomPanel.add(statsLabel, BorderLayout.NORTH);
        bottomPanel.add(playAgainButton, BorderLayout.SOUTH);

        card.add(bottomPanel, BorderLayout.SOUTH);

        add(card);
        setVisible(true);
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(180, 42));
        btn.setFocusPainted(false);
        btn.setBackground(new Color(46, 204, 113));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 17));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder());

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(60, 220, 130));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(46, 204, 113));
            }
        });

        return btn;
    }

    static class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;

            GradientPaint gp = new GradientPaint(
                    0, 0, new Color(10, 10, 18),
                    getWidth(), getHeight(), new Color(28, 30, 44)
            );

            g2d.setPaint(gp);
            g2d.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}