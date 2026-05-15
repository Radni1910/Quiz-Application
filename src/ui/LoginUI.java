package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.GroupLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import service.UserService;

public class LoginUI extends JFrame {

    public LoginUI() {
        setTitle("Quiz Master Pro - Login");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setContentPane(new GradientPanel());
        setLayout(new GridBagLayout());

        JPanel mainCard = new JPanel(new BorderLayout(25, 20));
        mainCard.setPreferredSize(new Dimension(820, 520));
        mainCard.setBackground(new Color(24, 26, 38));
        mainCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 76, 98), 1, true),
                new EmptyBorder(30, 30, 30, 30)
        ));

        JPanel headerPanel = new JPanel(new BorderLayout(20, 10));
        headerPanel.setOpaque(false);

        JLabel logoLabel = createLogoLabel();
        headerPanel.add(logoLabel, BorderLayout.WEST);

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        

        JLabel title = new JLabel("Welcome to Quiz Master ");
title.setFont(new Font("SansSerif", Font.BOLD, 34));
title.setForeground(Color.WHITE);
title.setAlignmentX(Component.LEFT_ALIGNMENT);

JLabel subtitle = new JLabel("Login to continue your quiz journey");
subtitle.setFont(new Font("Arial", Font.PLAIN, 17));
subtitle.setForeground(new Color(185, 185, 195));
subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

titlePanel.add(Box.createVerticalStrut(15));
titlePanel.add(title);
titlePanel.add(Box.createVerticalStrut(10));
titlePanel.add(subtitle);

        headerPanel.add(titlePanel, BorderLayout.CENTER);
        mainCard.add(headerPanel, BorderLayout.NORTH);

        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);

        JPanel formPanel = new JPanel();
        formPanel.setPreferredSize(new Dimension(560, 250));
        formPanel.setBackground(new Color(34, 38, 54));
        formPanel.setBorder(new EmptyBorder(35, 45, 35, 45));

        GroupLayout layout = new GroupLayout(formPanel);
        formPanel.setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setForeground(Color.WHITE);
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 22));

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 22));

        JTextField usernameField = new JTextField();
        styleTextField(usernameField);

        JPasswordField passwordField = new JPasswordField();
        styleTextField(passwordField);

        JButton loginButton = createButton("Login", new Color(46, 204, 113));
        JButton registerButton = createButton("Register", new Color(52, 152, 219));

        layout.setHorizontalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addComponent(usernameLabel)
                                        .addComponent(passwordLabel))
                                .addGap(30)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                                        .addComponent(usernameField, GroupLayout.PREFERRED_SIZE, 250, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(passwordField, GroupLayout.PREFERRED_SIZE, 250, GroupLayout.PREFERRED_SIZE)))
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(loginButton, GroupLayout.PREFERRED_SIZE, 140, GroupLayout.PREFERRED_SIZE)
                                .addGap(25)
                                .addComponent(registerButton, GroupLayout.PREFERRED_SIZE, 140, GroupLayout.PREFERRED_SIZE))
        );

        layout.setVerticalGroup(
                layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                                .addComponent(usernameLabel)
                                .addComponent(usernameField, GroupLayout.PREFERRED_SIZE, 42, GroupLayout.PREFERRED_SIZE))
                        .addGap(18)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                                .addComponent(passwordLabel)
                                .addComponent(passwordField, GroupLayout.PREFERRED_SIZE, 42, GroupLayout.PREFERRED_SIZE))
                        .addGap(28)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                                .addComponent(loginButton, GroupLayout.PREFERRED_SIZE, 42, GroupLayout.PREFERRED_SIZE)
                                .addComponent(registerButton, GroupLayout.PREFERRED_SIZE, 42, GroupLayout.PREFERRED_SIZE))

                                .addGap(20)  
        );

        GridBagConstraints centerGbc = new GridBagConstraints();
centerGbc.gridx = 0;
centerGbc.gridy = 0;
centerGbc.weightx = 1;
centerGbc.weighty = 1;
centerGbc.anchor = GridBagConstraints.CENTER;

centerWrapper.add(formPanel, centerGbc);
        mainCard.add(centerWrapper, BorderLayout.CENTER);

        loginButton.addActionListener(e -> {
    String username = usernameField.getText().trim();
    String password = new String(passwordField.getPassword()).trim();

    if (username.isEmpty() || password.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter username and password.");
        return;
    }

    

    boolean validUser = UserService.loginUser(username, password);

    if (validUser) {
        dispose();
        new CategoryUI(username);
    } else {
        JOptionPane.showMessageDialog(this, "Invalid username or password.");
    }
});

registerButton.addActionListener(e -> {
    System.out.println("Opening Register Page...");
    dispose();
    new RegisterUI();
});

        add(mainCard);
        setVisible(true);
    }

    private void styleTextField(JTextField field) {
        field.setFont(new Font("Arial", Font.PLAIN, 18));
        field.setBackground(new Color(15, 16, 24));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(95, 100, 125), 1, true),
                new EmptyBorder(8, 12, 8, 12)
        ));
    }

    private JLabel createLogoLabel() {
        try {
            ImageIcon icon = new ImageIcon("quiz_logo.png");
            if (icon.getIconWidth() > 0) {
                Image img = icon.getImage().getScaledInstance(90, 90, Image.SCALE_SMOOTH);
                JLabel label = new JLabel(new ImageIcon(img));
                label.setPreferredSize(new Dimension(100, 100));
                return label;
            }
        } catch (Exception ignored) {
        }

        JLabel fallback = new JLabel("🧠", SwingConstants.CENTER);
        fallback.setPreferredSize(new Dimension(100, 100));
        fallback.setFont(new Font("SansSerif", Font.PLAIN, 60));
        fallback.setForeground(Color.WHITE);
        return fallback;
    }

    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 18));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder());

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

    static class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;

            Color color1 = new Color(10, 10, 18);
            Color color2 = new Color(28, 30, 44);

            GradientPaint gp = new GradientPaint(
                    0, 0, color1,
                    getWidth(), getHeight(), color2
            );

            g2d.setPaint(gp);
            g2d.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}