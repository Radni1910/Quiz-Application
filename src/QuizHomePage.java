import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import ui.LoginUI;

public class QuizHomePage {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(QuizHomePage::new);
    }
   private void showInstructionsDialog(JFrame parent) {
    JDialog dialog = new JDialog(parent, "Instructions", true);
    dialog.setSize(650, 500);
    dialog.setLocationRelativeTo(parent);
    dialog.setResizable(false);
    dialog.setLayout(new BorderLayout());

    JPanel panel = new JPanel();
    panel.setBackground(new Color(24, 26, 38));
    panel.setBorder(BorderFactory.createEmptyBorder(30, 45, 30, 45));
    panel.setLayout(new BorderLayout(20, 20));

    JLabel title = new JLabel("Quiz Instructions", JLabel.CENTER);
    title.setFont(new Font("SansSerif", Font.BOLD, 26));
    title.setForeground(Color.WHITE);

    JLabel rules = new JLabel(
            "<html><div style='width:520px; font-size:15px; color:#dcdde1; line-height:1.8;'>" +
                    "1. Enter your username to begin.<br><br>" +
                    "2. Choose a quiz category.<br><br>" +
                    "3. Each question has 4 options.<br><br>" +
                    "4. Only one option is correct.<br><br>" +
                    "5. Each question has a 30-second timer.<br><br>" +
                    "6. Your score will be saved to the leaderboard." +
                    "</div></html>"
    );

    JButton okBtn = new JButton("Got it");
    okBtn.setPreferredSize(new Dimension(160, 42));
    okBtn.setBackground(new Color(52, 152, 219));
    okBtn.setForeground(Color.WHITE);
    okBtn.setFont(new Font("Arial", Font.BOLD, 16));
    okBtn.setFocusPainted(false);
    okBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    okBtn.addActionListener(ev -> dialog.dispose());

    JPanel buttonPanel = new JPanel();
    buttonPanel.setOpaque(false);
    buttonPanel.add(okBtn);

    panel.add(title, BorderLayout.NORTH);
    panel.add(rules, BorderLayout.CENTER);
    panel.add(buttonPanel, BorderLayout.SOUTH);

    dialog.add(panel);
    dialog.setVisible(true);
}

    public QuizHomePage() {
        JFrame frame = new JFrame("Quiz App");
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                int w = getWidth();
                int h = getHeight();

                Color color1 = new Color(18, 18, 18);
                Color color2 = new Color(40, 40, 40);
                GradientPaint gp = new GradientPaint(0, 0, color1, w, h, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };

        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(Box.createVerticalStrut(80));

        JLabel logoLabel = createLogoLabel();
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(logoLabel);

        JLabel title = new JLabel("Quiz Master");
        title.setFont(new Font("Verdana", Font.BOLD, 48));
        title.setForeground(new Color(230, 230, 230));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Test Your Knowledge!");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 24));
        subtitle.setForeground(new Color(180, 180, 180));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(Box.createVerticalStrut(20));
        panel.add(title);
        panel.add(Box.createVerticalStrut(10));
        panel.add(subtitle);
        panel.add(Box.createVerticalStrut(60));

        JButton startBtn = createButton("Start Quiz", new Color(72, 145, 220));
        JButton instructionBtn = createButton("Instructions", new Color(123, 104, 238));
        JButton exitBtn = createButton("Exit", new Color(200, 72, 72));

        panel.add(startBtn);
        panel.add(Box.createVerticalStrut(20));
        panel.add(instructionBtn);
        panel.add(Box.createVerticalStrut(20));
        panel.add(exitBtn);

        startBtn.addActionListener(e -> {
            frame.dispose();
            new LoginUI();   // open your login screen
        });

        instructionBtn.addActionListener(e -> showInstructionsDialog(frame));

        exitBtn.addActionListener(e -> System.exit(0));

        frame.add(panel);
        frame.setVisible(true);
    }

    private JLabel createLogoLabel() {
        try {
            ImageIcon icon = new ImageIcon("quiz_logo.png");
            if (icon.getIconWidth() <= 0) {
                JLabel fallback = new JLabel("🧠");
                fallback.setFont(new Font("SansSerif", Font.PLAIN, 80));
                fallback.setForeground(Color.WHITE);
                return fallback;
            }

            Image img = icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
            return new JLabel(new ImageIcon(img));
        } catch (Exception e) {
            JLabel fallback = new JLabel("🧠");
            fallback.setFont(new Font("SansSerif", Font.PLAIN, 80));
            fallback.setForeground(Color.WHITE);
            return fallback;
        }
    }

    static JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(250, 50));
        btn.setPreferredSize(new Dimension(250, 50));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setFocusPainted(false);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 20));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(color.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(color);
            }
        });

        return btn;
    }
} 
