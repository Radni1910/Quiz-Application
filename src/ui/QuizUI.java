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
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;

import model.Question;
import service.LeaderboardService;
import service.QuizService;



public class QuizUI extends JFrame {

    private final String username;
    private final String categoryName;
    private final List<Question> questions;

    private int currentIndex = 0;
    private int score = 0;
    private int timeLeft = 30;

    private JLabel questionLabel;
    private JLabel timerLabel;
    private JRadioButton[] optionButtons;
    private ButtonGroup group;
    private Timer timer;

    private void showResultDialog() {

    JDialog dialog = new JDialog(this, "Quiz Result", true);
    dialog.setSize(400, 300);
    dialog.setLocationRelativeTo(this);
    dialog.setLayout(new BorderLayout());

    JPanel panel = new JPanel();
    panel.setBackground(new Color(24, 26, 38));
    panel.setLayout(new GridLayout(5, 1, 10, 10));
    panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

    JLabel title = new JLabel("Quiz Finished!", JLabel.CENTER);
    title.setFont(new Font("Arial", Font.BOLD, 20));
    title.setForeground(Color.WHITE);

    JLabel userLabel = new JLabel("User: " + username, JLabel.CENTER);
    JLabel catLabel = new JLabel("Category: " + categoryName, JLabel.CENTER);
    JLabel scoreLabel = new JLabel("Score: " + score, JLabel.CENTER);

    userLabel.setForeground(Color.LIGHT_GRAY);
    catLabel.setForeground(Color.LIGHT_GRAY);
    scoreLabel.setForeground(new Color(46, 204, 113));

    JButton okBtn = new JButton("View Leaderboard");
    okBtn.setFocusPainted(false);
    okBtn.setBackground(new Color(52, 152, 219));
    okBtn.setForeground(Color.WHITE);
    okBtn.setFont(new Font("Arial", Font.BOLD, 14));

    okBtn.addActionListener(e -> {
        dialog.dispose();
        dispose();
        new LeaderboardUI(username);
    });

    panel.add(title);
    panel.add(userLabel);
    panel.add(catLabel);
    panel.add(scoreLabel);
    panel.add(okBtn);

    dialog.add(panel);
    dialog.setVisible(true);
}


    public QuizUI(String username, String categoryName, int categoryId) {
        this.username = username;
        this.categoryName = categoryName;
        this.questions = QuizService.fetchQuestions(10, categoryId);

        setTitle("Quiz - " + categoryName);
        setSize(1050, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setContentPane(new GradientPanel());
        setLayout(new GridBagLayout());

        JPanel card = new JPanel(new BorderLayout(20, 20));
        card.setPreferredSize(new Dimension(850, 520));
        card.setBackground(new Color(24, 26, 38));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 76, 98), 1),
                new EmptyBorder(25, 25, 25, 25)
        ));

        JLabel title = new JLabel("Quiz - " + categoryName, JLabel.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        title.setForeground(Color.WHITE);

        timerLabel = new JLabel("Time: 30", JLabel.RIGHT);
        timerLabel.setFont(new Font("Arial", Font.BOLD, 18));
        timerLabel.setForeground(new Color(46, 204, 113));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(title, BorderLayout.CENTER);
        topPanel.add(timerLabel, BorderLayout.EAST);
        card.add(topPanel, BorderLayout.NORTH);

        questionLabel = new JLabel("", JLabel.LEFT);
        questionLabel.setVerticalAlignment(JLabel.TOP);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 18));
        questionLabel.setForeground(Color.WHITE);

        JPanel questionPanel = new JPanel(new BorderLayout());
        questionPanel.setBackground(new Color(34, 38, 54));
        questionPanel.setBorder(new EmptyBorder(30, 40, 30, 25));
        questionPanel.add(questionLabel, BorderLayout.CENTER);

        card.add(questionPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout(15, 15));
        bottomPanel.setOpaque(false);

        JPanel optionsPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        optionsPanel.setOpaque(false);

        optionButtons = new JRadioButton[4];
        group = new ButtonGroup();

        for (int i = 0; i < 4; i++) {
    optionButtons[i] = new JRadioButton();
    optionButtons[i].setFont(new Font("Arial", Font.BOLD, 17));
    optionButtons[i].setBackground(new Color(34, 38, 54));
    optionButtons[i].setForeground(Color.WHITE);
    optionButtons[i].setFocusPainted(false);
    optionButtons[i].setCursor(new Cursor(Cursor.HAND_CURSOR));
    optionButtons[i].setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));

    final int index = i;

    optionButtons[i].addActionListener(e -> {
        for (JRadioButton btn : optionButtons) {
            btn.setBackground(new Color(34, 38, 54));
        }
        optionButtons[index].setBackground(new Color(52, 152, 219));
    });

    group.add(optionButtons[i]);
    optionsPanel.add(optionButtons[i]);
}

JButton nextButton = createButton("Next");

bottomPanel.add(optionsPanel, BorderLayout.CENTER);
bottomPanel.add(nextButton, BorderLayout.SOUTH);

card.add(bottomPanel, BorderLayout.SOUTH);

nextButton.addActionListener(e -> checkAnswerAndNext());

add(card);

if (questions.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Could not load quiz questions.");
    dispose();
    new CategoryUI(username);
    return;
}

        loadQuestion();
        setVisible(true);
    }

    private void loadQuestion() {
        if (timer != null) {
            timer.stop();
        }

        if (currentIndex >= questions.size()) {
            finishQuiz();
            return;
        }

        Question q = questions.get(currentIndex);

        questionLabel.setText(
    "<html><div style='width:100%; text-align:left; line-height:1.5;'>"
    + "<b>Q" + (currentIndex + 1) + ":</b> "
    + q.getQuestionText()
    + "</div></html>"
);

        for (int i = 0; i < 4; i++) {
            optionButtons[i].setText(q.getOptions().get(i));
        }

        group.clearSelection();
        startTimer();
    }

    private long endTime;

private void startTimer() {
    timeLeft = 30;
    endTime = System.currentTimeMillis() + (timeLeft * 1000L);

    timerLabel.setText("Time: " + timeLeft);

    timer = new Timer(200, e -> {
        long remainingMillis = endTime - System.currentTimeMillis();
        timeLeft = (int) Math.ceil(remainingMillis / 1000.0);

        if (timeLeft < 0) {
            timeLeft = 0;
        }

        timerLabel.setText("Time: " + timeLeft);

        if (timeLeft <= 5) {
            timerLabel.setForeground(new Color(231, 76, 60));
        } else {
            timerLabel.setForeground(new Color(46, 204, 113));
        }

        if (timeLeft <= 0) {
            timer.stop();
            currentIndex++;
            loadQuestion();
        }
    });

    timer.start();
}

    private void checkAnswerAndNext() {
        if (timer != null) {
            timer.stop();
        }

        Question q = questions.get(currentIndex);

        for (JRadioButton button : optionButtons) {
            if (button.isSelected() && button.getText().equals(q.getCorrectAnswer())) {
                score++;
                break;
            }
        }

        currentIndex++;
        loadQuestion();
    }

    private void finishQuiz() {
        if (timer != null) {
            timer.stop();
        }

        LeaderboardService.saveScore(username, categoryName, score);

        showResultDialog();

        dispose();
        new LeaderboardUI(username);
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(180, 42));
        btn.setFocusPainted(false);
        btn.setBackground(new Color(52, 152, 219));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 17));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder());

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