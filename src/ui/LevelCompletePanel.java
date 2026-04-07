package ui;

import model.GameSession;
import ui.SoundPlayer;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LevelCompletePanel extends JPanel {
    private final GameSession session;

    private final JLabel titleLabel;
    private final JLabel levelLabel;
    private final JLabel modeLabel;
    private final JLabel correctLabel;
    private final JLabel attemptedLabel;
    private final JLabel starsLabel;
    private final JLabel streakLabel;
    private final JLabel scoreLabel;
    private final JLabel celebrationLabel;

    public LevelCompletePanel(MainFrame frame, GameSession session) {
        this.session = session;

        setLayout(new BorderLayout(20, 20));
        setBackground(UITheme.BACKGROUND);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        titleLabel = UITheme.createTitleLabel("Amazing! You Completed the Level!");
        celebrationLabel = UITheme.createSubtitleLabel("You are a spelling star!");

        JPanel headerPanel = new JPanel(new GridLayout(2, 1, 8, 8));
        headerPanel.setOpaque(false);
        headerPanel.add(titleLabel);
        headerPanel.add(celebrationLabel);

        JPanel summaryCard = UITheme.createCardPanel();
        summaryCard.setLayout(new GridLayout(7, 1, 15, 15));
        summaryCard.setBorder(new EmptyBorder(30, 30, 30, 30));

        levelLabel = UITheme.createSubtitleLabel("");
        modeLabel = UITheme.createSubtitleLabel("");
        correctLabel = UITheme.createSubtitleLabel("");
        attemptedLabel = UITheme.createSubtitleLabel("");
        starsLabel = UITheme.createSubtitleLabel("");
        streakLabel = UITheme.createSubtitleLabel("");
        scoreLabel = UITheme.createSubtitleLabel("");

        summaryCard.add(levelLabel);
        summaryCard.add(modeLabel);
        summaryCard.add(correctLabel);
        summaryCard.add(attemptedLabel);
        summaryCard.add(starsLabel);
        summaryCard.add(streakLabel);
        summaryCard.add(scoreLabel);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);
        summaryCard.setPreferredSize(new Dimension(600, 380));
        centerPanel.add(summaryCard);

        JButton playAgainButton = UITheme.createStyledButton("Try Again", UITheme.SUCCESS);
        JButton chooseModeButton = UITheme.createStyledButton("Pick Another Game", UITheme.SECONDARY);
        JButton progressButton = UITheme.createStyledButton("View Progress", UITheme.PRIMARY);
        JButton summaryButton = UITheme.createStyledButton("Session Summary", UITheme.PRIMARY.darker());
        JButton menuButton = UITheme.createStyledButton("Home", UITheme.SOFT_PURPLE);

        playAgainButton.addActionListener(e -> frame.startGameForMode(session.getMode()));
        chooseModeButton.addActionListener(e -> frame.showScreen(MainFrame.MODE_SELECT));
        progressButton.addActionListener(e -> frame.showScreen(MainFrame.PROGRESS));
        summaryButton.addActionListener(e -> frame.showScreen(MainFrame.SESSION_SUMMARY));
        menuButton.addActionListener(e -> frame.showScreen(MainFrame.MAIN_MENU));

        JPanel buttonPanel = new JPanel(new GridLayout(3, 2, 15, 15));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(new EmptyBorder(10, 180, 20, 180));
        buttonPanel.add(playAgainButton);
        buttonPanel.add(chooseModeButton);
        buttonPanel.add(progressButton);
        buttonPanel.add(summaryButton);
        buttonPanel.add(menuButton);
        buttonPanel.add(new JLabel(""));

        add(headerPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        refresh();
    }

    public void refresh() {
        levelLabel.setText("Level: " + session.getLevel());
        modeLabel.setText("Mode: " + session.getMode());
        correctLabel.setText("Correct Answers: " + session.getCorrectAnswers());
        attemptedLabel.setText("Total Attempts: " + session.getTotalQuestions());
        starsLabel.setText("Stars Earned: " + session.getStarsEarned());
        streakLabel.setText("Best Streak: " + session.getBestStreak());
        scoreLabel.setText("Score: " + session.getScorePercentage() + "%");

        SoundPlayer.playCelebrate(session.isSoundEnabled());
    }
}