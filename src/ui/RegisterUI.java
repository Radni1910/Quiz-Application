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
import java.awt.Image;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.GroupLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import service.UserService;

public class RegisterUI extends JFrame {

    private void showSuccessDialog(String username) {
    JDialog dialog = new JDialog(this, "Success", true);
    dialog.setSize(420, 250);
    dialog.setLocationRelativeTo(this);
    dialog.setLayout(new BorderLayout());

    JPanel panel = new JPanel();
    panel.setBackground(new Color(24, 26, 38));
    panel.setLayout(new BorderLayout(15, 15));
    panel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

    JLabel title = new JLabel(" Registration Successful", JLabel.CENTER);
    title.setFont(new Font("Arial", Font.BOLD, 20));
    title.setForeground(new Color(46, 204, 113));

    JLabel message = new JLabel(
        "<html><center>Welcome, <b>" + username + "</b>!<br>You can now start your quiz.</center></html>",
        JLabel.CENTER
    );
    message.setFont(new Font("Arial", Font.PLAIN, 14));
    message.setForeground(Color.LIGHT_GRAY);

    JButton continueBtn = new JButton("Continue");
    continueBtn.setFocusPainted(false);
    continueBtn.setBackground(new Color(52, 152, 219));
    continueBtn.setForeground(Color.WHITE);
    continueBtn.setFont(new Font("Arial", Font.BOLD, 14));
    continueBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

    continueBtn.addActionListener(e -> {
        dialog.dispose();
        dispose();
        new CategoryUI(username);  // 🔥 direct navigation
    });

    JPanel btnPanel = new JPanel();
    btnPanel.setBackground(new Color(24, 26, 38));
    btnPanel.add(continueBtn);

    panel.add(title, BorderLayout.NORTH);
    panel.add(message, BorderLayout.CENTER);
    panel.add(btnPanel, BorderLayout.SOUTH);

    dialog.add(panel);
    dialog.setVisible(true);
}

    public RegisterUI() {
        setTitle("Quiz Master - Register");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setContentPane(new GradientPanel());
        setLayout(new GridBagLayout());

        JPanel mainCard = new JPanel(new BorderLayout(25, 20));
        mainCard.setPreferredSize(new Dimension(820, 620));
        mainCard.setBackground(new Color(24, 26, 38));
        mainCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 76, 98), 1),
                new EmptyBorder(30, 30, 30, 30)
        ));

        JPanel headerPanel = new JPanel(new BorderLayout(20, 10));
        headerPanel.setOpaque(false);

        JLabel logoLabel = createLogoLabel();
        headerPanel.add(logoLabel, BorderLayout.WEST);

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Create Your Account");
        title.setFont(new Font("SansSerif", Font.BOLD, 34));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Register to start your quiz journey");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 17));
        subtitle.setForeground(new Color(185, 185, 195));

        titlePanel.add(Box.createVerticalStrut(10));
        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(8));
        titlePanel.add(subtitle);

        headerPanel.add(titlePanel, BorderLayout.CENTER);
        mainCard.add(headerPanel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel();
        formPanel.setPreferredSize(new Dimension(560, 360));
        formPanel.setBackground(new Color(34, 38, 54));
        formPanel.setBorder(new EmptyBorder(30, 35, 40, 35));

        GroupLayout layout = new GroupLayout(formPanel);
        formPanel.setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        JLabel nameLabel = createLabel("Username");
        JLabel emailLabel = createLabel("Email");
        JLabel passwordLabel = createLabel("Password");

        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        styleTextField(nameField);
        styleTextField(emailField);
        styleTextField(passwordField);

        JButton registerButton = createButton("Register", new Color(52, 152, 219));
        JButton backButton = createButton("Back to Login", new Color(120, 120, 140));

        layout.setHorizontalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addComponent(nameLabel)
                                        .addComponent(emailLabel)
                                        .addComponent(passwordLabel)
                                )
                                .addGap(30)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addComponent(nameField, 260, 260, 260)
                                        .addComponent(emailField, 260, 260, 260)
                                        .addComponent(passwordField, 260, 260, 260)
                                )
                        )
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(registerButton, 150, 150, 150)
                                .addGap(25)
                                .addComponent(backButton, 170, 170, 170))
        );

        layout.setVerticalGroup(
                layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                                .addComponent(nameLabel)
                                .addComponent(nameField, 42, 42, 42))
                        .addGap(14)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                                .addComponent(emailLabel)
                                .addComponent(emailField, 42, 42, 42))
                        .addGap(14)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                                .addComponent(passwordLabel)
                                .addComponent(passwordField, 42, 42, 42))
                        
                        .addGap(28)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                                .addComponent(registerButton, 42, 42, 42)
                                .addComponent(backButton, 42, 42, 42))
        );

        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);
        centerWrapper.add(formPanel);

        mainCard.add(centerWrapper, BorderLayout.CENTER);

        registerButton.addActionListener(e -> {
            System.out.println("Register clicked");

            String username = nameField.getText().trim();
            String email = emailField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();


            if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }

            if (!email.contains("@") || !email.contains(".")) {
                JOptionPane.showMessageDialog(this, "Enter a valid email.");
                return;
            }

            // if (!password.equals(confirmPassword)) {
            //     JOptionPane.showMessageDialog(this, "Passwords do not match.");
            //     return;
            // }

            if (UserService.usernameExists(username)) {
                JOptionPane.showMessageDialog(this, "Username already exists.");
                return;
            }

            if (UserService.emailExists(email)) {
                JOptionPane.showMessageDialog(this, "Email already exists.");
                return;
            }

            boolean success = UserService.registerUser(username, email, password);

            if (success) {
                showSuccessDialog(username);
dispose();
new CategoryUI(username);
            } else {
                JOptionPane.showMessageDialog(this, "Registration failed. Check terminal.");
            }
        });

        backButton.addActionListener(e -> {
            dispose();
            new LoginUI();
        });

        add(mainCard);
        revalidate();
        repaint();
        setVisible(true);
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.PLAIN, 22));
        return label;
    }

    private void styleTextField(JTextField field) {
        field.setFont(new Font("Arial", Font.PLAIN, 18));
        field.setBackground(new Color(15, 16, 24));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(95, 100, 125), 1),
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
        } catch (Exception ignored) {}

        JLabel fallback = new JLabel("🧠", SwingConstants.CENTER);
        fallback.setPreferredSize(new Dimension(100, 100));
        fallback.setFont(new Font("SansSerif", Font.PLAIN, 60));
        fallback.setForeground(Color.WHITE);
        return fallback;
    }

    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setEnabled(true);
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
        public GradientPanel() {
            setLayout(new GridBagLayout());
        }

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