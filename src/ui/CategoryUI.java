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
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class CategoryUI extends JFrame {

    public CategoryUI(String username) {
        setTitle("Select Category");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setContentPane(new GradientPanel());
        setLayout(new GridBagLayout());

        // Main Card
        JPanel mainCard = new JPanel(new BorderLayout(20, 20));
        mainCard.setPreferredSize(new Dimension(700, 450));
        mainCard.setBackground(new Color(24, 26, 38));
        mainCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 76, 98), 1),
                new EmptyBorder(30, 30, 30, 30)
        ));

        // Title
        JLabel title = new JLabel("Choose Category", JLabel.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 32));
        title.setForeground(Color.WHITE);

        mainCard.add(title, BorderLayout.NORTH);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(new EmptyBorder(30, 50, 30, 50));

        JButton compBtn = createButton(" JAVA");
        JButton mathBtn = createButton("Math");
        JButton sportsBtn = createButton(" Sports");
        JButton generalBtn = createButton(" General Knowledge");

        buttonPanel.add(compBtn);
        buttonPanel.add(mathBtn);
        buttonPanel.add(sportsBtn);
        buttonPanel.add(generalBtn);

        mainCard.add(buttonPanel, BorderLayout.CENTER);

        // Add actions
        compBtn.addActionListener(e -> startQuiz(username, "JAVA", 18));
        mathBtn.addActionListener(e -> startQuiz(username, "Math", 19));
        sportsBtn.addActionListener(e -> startQuiz(username, "Sports", 21));
        generalBtn.addActionListener(e -> startQuiz(username, "General Knowledge", 9));

        add(mainCard);
        setVisible(true);
    }

    private void startQuiz(String username, String categoryName, int categoryId) {
        dispose();
        new QuizUI(username, categoryName, categoryId);
    }

    // 🎯 Styled Button
    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 18));
        btn.setBackground(new Color(52, 152, 219));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(70, 170, 255));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(52, 152, 219));
            }
        });

        return btn;
    }

    // 🌌 Background Gradient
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