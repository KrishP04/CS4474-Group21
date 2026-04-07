package ui;

import model.GameSession;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class SessionSummaryPanel extends JPanel {
    private final GameSession session;

    private final JLabel levelLabel;
    private final JLabel modeLabel;
    private final JLabel scoreLabel;
    private final JLabel starsLabel;
    private final JLabel streakLabel;
    private final JLabel badgeCountLabel;

    public SessionSummaryPanel(MainFrame frame, GameSession session) {
        this.session = session;

        setLayout(new BorderLayout(20, 20));
        setBackground(UITheme.BACKGROUND);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = UITheme.createTitleLabel("Session Summary");

        JPanel card = UITheme.createCardPanel();
        card.setLayout(new GridLayout(6, 1, 15, 15));
        card.setBorder(new EmptyBorder(30, 30, 30, 30));

        levelLabel = UITheme.createSubtitleLabel("");
        modeLabel = UITheme.createSubtitleLabel("");
        scoreLabel = UITheme.createSubtitleLabel("");
        starsLabel = UITheme.createSubtitleLabel("");
        streakLabel = UITheme.createSubtitleLabel("");
        badgeCountLabel = UITheme.createSubtitleLabel("");

        card.add(levelLabel);
        card.add(modeLabel);
        card.add(scoreLabel);
        card.add(starsLabel);
        card.add(streakLabel);
        card.add(badgeCountLabel);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);
        card.setPreferredSize(new Dimension(600, 320));
        centerPanel.add(card);

        JButton rewardsButton = UITheme.createStyledButton("View Rewards", UITheme.SECONDARY);
        JButton progressButton = UITheme.createStyledButton("View Progress", UITheme.SUCCESS);
        JButton homeButton = UITheme.createStyledButton("Home", UITheme.PRIMARY);

        rewardsButton.addActionListener(e -> frame.showScreen(MainFrame.REWARDS));
        progressButton.addActionListener(e -> frame.showScreen(MainFrame.PROGRESS));
        homeButton.addActionListener(e -> frame.showScreen(MainFrame.MAIN_MENU));

        JPanel bottomPanel = new JPanel();
        bottomPanel.setOpaque(false);
        bottomPanel.add(rewardsButton);
        bottomPanel.add(progressButton);
        bottomPanel.add(homeButton);

        add(title, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        refresh();
    }

    public void refresh() {
        levelLabel.setText("Level: " + session.getLevel());
        modeLabel.setText("Mode: " + session.getMode());
        scoreLabel.setText("Score: " + session.getCorrectAnswers() + "/" + session.getTotalQuestions()
                + " (" + session.getScorePercentage() + "%)");
        starsLabel.setText("Stars Earned: " + session.getStarsEarned());
        streakLabel.setText("Best Streak: " + session.getBestStreak());
        badgeCountLabel.setText("Badges Unlocked: " + session.getBadges().size());
    }
}