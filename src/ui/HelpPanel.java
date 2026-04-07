package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class HelpPanel extends JPanel {
    public HelpPanel(MainFrame frame) {
        setLayout(new BorderLayout(18, 18));
        setBackground(UITheme.BACKGROUND);
        setBorder(new EmptyBorder(22, 22, 22, 22));

        JLabel title = UITheme.createTitleLabel("Help and About");
        JLabel subtitle = UITheme.createInfoLabel("Learn about the game and its features");
        subtitle.setBorder(new EmptyBorder(0, 0, 6, 0));

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        header.add(title);
        header.add(Box.createVerticalStrut(4));
        header.add(subtitle);

        JPanel content = new JPanel(new GridLayout(1, 2, 16, 16));
        content.setOpaque(false);

        JPanel leftCard = UITheme.createCardPanel();
        leftCard.setLayout(new BoxLayout(leftCard, BoxLayout.Y_AXIS));
        leftCard.setBorder(new EmptyBorder(24, 24, 24, 24));

        JLabel welcomeTitle = UITheme.createSectionLabel("Welcome");
        welcomeTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel welcomeText = new JLabel(
                "<html><div style='line-height:1.5;'>" +
                        "Spelling Adventure is an educational game that helps children practice spelling through fun and interactive activities." +
                        "</div></html>"
        );
        welcomeText.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 16));
        welcomeText.setForeground(UITheme.TEXT_MID);
        welcomeText.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel modesTitle = UITheme.createSectionLabel("Game Modes");
        modesTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel modesList = new JPanel();
        modesList.setOpaque(false);
        modesList.setLayout(new GridLayout(4, 1, 10, 10));
        modesList.setAlignmentX(Component.LEFT_ALIGNMENT);

        modesList.add(createInfoItem("Classic", "Read the clue and type the answer."));
        modesList.add(createInfoItem("Unscramble", "Reorder mixed letters to form the word."));
        modesList.add(createInfoItem("Missing Letters", "Fill in the missing letters."));
        modesList.add(createInfoItem("Multiple Choice", "Choose the correct answer."));

        leftCard.add(welcomeTitle);
        leftCard.add(Box.createVerticalStrut(8));
        leftCard.add(welcomeText);
        leftCard.add(Box.createVerticalStrut(18));
        leftCard.add(modesTitle);
        leftCard.add(Box.createVerticalStrut(10));
        leftCard.add(modesList);

        JPanel rightCard = UITheme.createCardPanel();
        rightCard.setLayout(new BoxLayout(rightCard, BoxLayout.Y_AXIS));
        rightCard.setBorder(new EmptyBorder(24, 24, 24, 24));

        JLabel featuresTitle = UITheme.createSectionLabel("Features");
        featuresTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel featuresList = new JPanel();
        featuresList.setOpaque(false);
        featuresList.setLayout(new GridLayout(5, 1, 10, 10));
        featuresList.setAlignmentX(Component.LEFT_ALIGNMENT);

        featuresList.add(createInfoItem("Stars and Streaks", "Earn rewards by answering correctly."));
        featuresList.add(createInfoItem("Badges", "Unlock achievements as you progress."));
        featuresList.add(createInfoItem("Hints", "Get help when you are stuck."));
        featuresList.add(createInfoItem("Sound Effects", "Hear feedback for correct and wrong answers."));
        featuresList.add(createInfoItem("Themes", "Change the look of the game in Settings."));

        JPanel redesignNote = UITheme.createBubblePanel(
                new Color(244, 250, 247), 22, new Insets(16, 16, 16, 16)
        );
        redesignNote.setLayout(new BorderLayout());
        redesignNote.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));
        redesignNote.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel redesignText = new JLabel(
                "<html><div style='line-height:1.5;'>" +
                        "This prototype was redesigned to improve learnability, feedback, engagement, and child-friendly interaction." +
                        "</div></html>"
        );
        redesignText.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 15));
        redesignText.setForeground(UITheme.TEXT_DARK);
        redesignNote.add(redesignText, BorderLayout.CENTER);

        rightCard.add(featuresTitle);
        rightCard.add(Box.createVerticalStrut(10));
        rightCard.add(featuresList);
        rightCard.add(Box.createVerticalStrut(16));
        rightCard.add(redesignNote);
        rightCard.add(Box.createVerticalGlue());

        content.add(leftCard);
        content.add(rightCard);

        JButton homeButton = UITheme.createStyledButton("Home", UITheme.PRIMARY);
        homeButton.addActionListener(e -> frame.showScreen(MainFrame.MAIN_MENU));

        JPanel bottom = new JPanel();
        bottom.setOpaque(false);
        bottom.add(homeButton);

        add(header, BorderLayout.NORTH);
        add(content, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
    }

    private JPanel createInfoItem(String title, String text) {
        JPanel item = UITheme.createBubblePanel(
                new Color(247, 250, 255), 20, new Insets(14, 14, 14, 14)
        );
        item.setLayout(new BoxLayout(item, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 16));
        titleLabel.setForeground(UITheme.TEXT_DARK);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel textLabel = new JLabel(
                "<html><div style='line-height:1.4;'>" + text + "</div></html>"
        );
        textLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 14));
        textLabel.setForeground(UITheme.TEXT_MID);
        textLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        item.add(titleLabel);
        item.add(Box.createVerticalStrut(4));
        item.add(textLabel);

        return item;
    }
}