package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class TutorialPanel extends JPanel {
    public TutorialPanel(MainFrame frame) {
        setLayout(new BorderLayout(18, 18));
        setBackground(UITheme.BACKGROUND);
        setBorder(new EmptyBorder(22, 22, 22, 22));

        JLabel title = UITheme.createTitleLabel("How to Play");
        JLabel subtitle = UITheme.createInfoLabel("Learn the steps before you begin");
        subtitle.setBorder(new EmptyBorder(0, 0, 6, 0));

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        header.add(title);
        header.add(Box.createVerticalStrut(4));
        header.add(subtitle);

        JPanel contentCard = UITheme.createCardPanel();
        contentCard.setLayout(new BorderLayout(18, 18));
        contentCard.setBorder(new EmptyBorder(24, 24, 24, 24));

        JPanel stepsPanel = new JPanel(new GridLayout(3, 2, 14, 14));
        stepsPanel.setOpaque(false);

        stepsPanel.add(createStepCard("1", "Pick a Level", "Choose Beginner, Intermediate, or Advanced."));
        stepsPanel.add(createStepCard("2", "Read the Clue", "Look carefully at the prompt before answering."));
        stepsPanel.add(createStepCard("3", "Type or Choose", "Enter the spelling answer or select the correct option."));
        stepsPanel.add(createStepCard("4", "Check Answer", "Press the button to see if your answer is correct."));
        stepsPanel.add(createStepCard("5", "Use a Hint", "If you get stuck, press Hint for extra help."));
        stepsPanel.add(createStepCard("6", "Earn Stars", "Build streaks, earn stars, and finish the level."));

        JPanel bottomInfo = UITheme.createBubblePanel(
                new Color(244, 250, 247), 24, new Insets(16, 18, 16, 18)
        );
        bottomInfo.setLayout(new BorderLayout());

        JLabel infoLabel = new JLabel(
                "<html><div style='text-align:center; line-height:1.5;'>" +
                        "<b>Goal:</b> Correct answers help you become a spelling star and unlock rewards." +
                        "</div></html>",
                SwingConstants.CENTER
        );
        infoLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 16));
        infoLabel.setForeground(UITheme.TEXT_DARK);
        bottomInfo.add(infoLabel, BorderLayout.CENTER);

        contentCard.add(stepsPanel, BorderLayout.CENTER);
        contentCard.add(bottomInfo, BorderLayout.SOUTH);

        JButton backButton = UITheme.createStyledButton("Back to Menu", UITheme.PRIMARY);
        backButton.addActionListener(e -> frame.showScreen(MainFrame.MAIN_MENU));

        JPanel bottom = new JPanel();
        bottom.setOpaque(false);
        bottom.add(backButton);

        add(header, BorderLayout.NORTH);
        add(contentCard, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
    }

    private JPanel createStepCard(String number, String title, String desc) {
        JPanel card = UITheme.createBubblePanel(
                new Color(247, 250, 255), 22, new Insets(16, 16, 16, 16)
        );
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel numberLabel = new JLabel(number, SwingConstants.CENTER);
        numberLabel.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 26));
        numberLabel.setForeground(UITheme.PRIMARY);
        numberLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 18));
        titleLabel.setForeground(UITheme.TEXT_DARK);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel descLabel = new JLabel(
                "<html><div style='text-align:center; line-height:1.4;'>" + desc + "</div></html>",
                SwingConstants.CENTER
        );
        descLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 14));
        descLabel.setForeground(UITheme.TEXT_MID);
        descLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(numberLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(titleLabel);
        card.add(Box.createVerticalStrut(6));
        card.add(descLabel);

        return card;
    }
}