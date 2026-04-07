package ui;

import model.GameSession;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ProgressPanel extends JPanel {
    private final GameSession session;

    private final JLabel levelValueLabel;
    private final JLabel modeValueLabel;
    private final JLabel scoreValueLabel;
    private final JLabel attemptsValueLabel;
    private final JLabel correctValueLabel;
    private final JLabel starsValueLabel;

    private final JProgressBar progressBar;
    private final JLabel progressTextLabel;

    public ProgressPanel(MainFrame frame, GameSession session) {
        this.session = session;

        setLayout(new BorderLayout(18, 18));
        setBackground(UITheme.BACKGROUND);
        setBorder(new EmptyBorder(22, 22, 22, 22));

        JLabel title = UITheme.createTitleLabel("My Progress");
        JLabel subtitle = UITheme.createInfoLabel("Track your learning progress and performance");
        subtitle.setBorder(new EmptyBorder(0, 0, 6, 0));

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        header.add(title);
        header.add(Box.createVerticalStrut(4));
        header.add(subtitle);

        JPanel mainCard = UITheme.createCardPanel();
        mainCard.setLayout(new BoxLayout(mainCard, BoxLayout.Y_AXIS));
        mainCard.setBorder(new EmptyBorder(24, 24, 24, 24));

        JPanel summaryRow = new JPanel(new GridLayout(1, 3, 14, 14));
        summaryRow.setOpaque(false);
        summaryRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        levelValueLabel = createValueLabel("");
        modeValueLabel = createValueLabel("");
        scoreValueLabel = createValueLabel("");

        summaryRow.add(createStatCard("Current Level", levelValueLabel));
        summaryRow.add(createStatCard("Current Mode", modeValueLabel));
        summaryRow.add(createStatCard("Score", scoreValueLabel));

        JPanel progressSection = UITheme.createBubblePanel(
                new Color(247, 250, 255), 22, new Insets(16, 16, 16, 16)
        );
        progressSection.setLayout(new BoxLayout(progressSection, BoxLayout.Y_AXIS));
        progressSection.setAlignmentX(Component.LEFT_ALIGNMENT);
        progressSection.setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));

        JLabel progressTitle = new JLabel("Overall Progress");
        progressTitle.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 18));
        progressTitle.setForeground(UITheme.TEXT_DARK);
        progressTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(false);
        progressBar.setForeground(UITheme.PRIMARY);
        progressBar.setBackground(Color.WHITE);
        progressBar.setPreferredSize(new Dimension(300, 24));
        progressBar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 24));
        progressBar.setBorder(BorderFactory.createLineBorder(new Color(210, 223, 242), 1, true));

        progressTextLabel = new JLabel("");
        progressTextLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 14));
        progressTextLabel.setForeground(UITheme.TEXT_MID);
        progressTextLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        progressSection.add(progressTitle);
        progressSection.add(Box.createVerticalStrut(10));
        progressSection.add(progressBar);
        progressSection.add(Box.createVerticalStrut(8));
        progressSection.add(progressTextLabel);

        JPanel statsGrid = new JPanel(new GridLayout(1, 3, 14, 14));
        statsGrid.setOpaque(false);
        statsGrid.setAlignmentX(Component.LEFT_ALIGNMENT);

        attemptsValueLabel = createValueLabel("");
        correctValueLabel = createValueLabel("");
        starsValueLabel = createValueLabel("");

        statsGrid.add(createStatCard("Attempts", attemptsValueLabel));
        statsGrid.add(createStatCard("Correct Answers", correctValueLabel));
        statsGrid.add(createStatCard("Stars Earned", starsValueLabel));

        JPanel noteCard = UITheme.createBubblePanel(
                new Color(244, 250, 247), 22, new Insets(14, 16, 14, 16)
        );
        noteCard.setLayout(new BorderLayout());
        noteCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        noteCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

        JLabel noteLabel = new JLabel(
                "<html><div style='line-height:1.5;'>Keep practicing to improve your score, earn more stars, and unlock rewards.</div></html>"
        );
        noteLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 14));
        noteLabel.setForeground(UITheme.TEXT_MID);
        noteCard.add(noteLabel, BorderLayout.CENTER);

        mainCard.add(summaryRow);
        mainCard.add(Box.createVerticalStrut(16));
        mainCard.add(progressSection);
        mainCard.add(Box.createVerticalStrut(16));
        mainCard.add(statsGrid);
        mainCard.add(Box.createVerticalStrut(16));
        mainCard.add(noteCard);

        JButton backButton = UITheme.createStyledButton("Back to Menu", UITheme.PRIMARY);
        backButton.addActionListener(e -> frame.showScreen(MainFrame.MAIN_MENU));

        JPanel bottom = new JPanel();
        bottom.setOpaque(false);
        bottom.add(backButton);

        add(header, BorderLayout.NORTH);
        add(mainCard, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        refresh();
    }

    public void refresh() {
        levelValueLabel.setText(session.getLevel());
        modeValueLabel.setText(session.getMode());
        scoreValueLabel.setText(session.getScorePercentage() + "%");

        attemptsValueLabel.setText(String.valueOf(session.getTotalQuestions()));
        correctValueLabel.setText(String.valueOf(session.getCorrectAnswers()));
        starsValueLabel.setText(String.valueOf(session.getStarsEarned()));

        int percentage = session.getScorePercentage();
        progressBar.setValue(percentage);
        progressTextLabel.setText("Progress: " + percentage + "% complete");
    }

    private JPanel createStatCard(String title, JLabel valueLabel) {
        JPanel card = UITheme.createBubblePanel(
                new Color(247, 250, 255), 22, new Insets(16, 16, 16, 16)
        );
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 16));
        titleLabel.setForeground(UITheme.TEXT_MID);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        valueLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(valueLabel);

        return card;
    }

    private JLabel createValueLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 24));
        label.setForeground(UITheme.TEXT_DARK);
        return label;
    }
}