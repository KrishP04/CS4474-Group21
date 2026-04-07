package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainMenuPanel extends JPanel {
    public MainMenuPanel(MainFrame frame) {
        setLayout(new BorderLayout());
        setBackground(UITheme.BACKGROUND);

        JPanel background = UITheme.createScreenBackgroundPanel();
        background.setLayout(new BorderLayout());
        background.setBorder(new EmptyBorder(24, 24, 24, 24));

        JPanel heroCard = UITheme.createCardPanel();
        heroCard.setLayout(new BorderLayout(20, 20));
        heroCard.setBorder(new EmptyBorder(28, 28, 28, 28));
        heroCard.setPreferredSize(new Dimension(900, 220));

        JPanel heroLeft = new JPanel();
        heroLeft.setOpaque(false);
        heroLeft.setLayout(new BoxLayout(heroLeft, BoxLayout.Y_AXIS));

        JLabel title = UITheme.createTitleLabel("Spelling Adventure");
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        title.setHorizontalAlignment(SwingConstants.LEFT);

        JLabel subtitle = new JLabel(
                "<html>Explore words, solve spelling challenges,<br>and collect stars as you play!</html>"
        );
        subtitle.setFont(new Font("Dialog", Font.PLAIN, 20));
        subtitle.setForeground(UITheme.TEXT_MID);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel badge = new JLabel("Fun Learning Game");
        badge.setOpaque(true);
        badge.setBackground(new Color(238, 244, 255));
        badge.setForeground(UITheme.PRIMARY);
        badge.setFont(new Font("Dialog", Font.BOLD, 14));
        badge.setBorder(new EmptyBorder(8, 14, 8, 14));
        badge.setAlignmentX(Component.LEFT_ALIGNMENT);

        heroLeft.add(badge);
        heroLeft.add(Box.createVerticalStrut(18));
        heroLeft.add(title);
        heroLeft.add(Box.createVerticalStrut(14));
        heroLeft.add(subtitle);

        JLabel mascot = new JLabel("★", SwingConstants.CENTER);
        mascot.setFont(new Font("Dialog", Font.PLAIN, 90));
        mascot.setForeground(UITheme.SOFT_PURPLE);

        JPanel heroRight = new JPanel(new GridBagLayout());
        heroRight.setOpaque(false);
        heroRight.add(mascot);

        heroCard.add(heroLeft, BorderLayout.CENTER);
        heroCard.add(heroRight, BorderLayout.EAST);

        JPanel menuCard = UITheme.createCardPanel();
        menuCard.setLayout(new GridLayout(8, 1, 14, 14));
        menuCard.setBorder(new EmptyBorder(24, 24, 24, 24));
        menuCard.setPreferredSize(new Dimension(430, 520));

        JButton startButton = UITheme.createStyledButton("Start Game", UITheme.PRIMARY);
        JButton tutorialButton = UITheme.createStyledButton("How to Play", UITheme.SOFT_PURPLE);
        JButton progressButton = UITheme.createStyledButton("My Progress", UITheme.SUCCESS);
        JButton rewardsButton = UITheme.createStyledButton("Rewards", UITheme.SECONDARY);
        JButton settingsButton = UITheme.createStyledButton("Settings", new Color(118, 126, 242));
        JButton helpButton = UITheme.createStyledButton("Help / About", new Color(88, 121, 174));
        JButton customWordsButton = UITheme.createStyledButton("Parent / Teacher Words", new Color(132, 108, 214));
        JButton exitButton = UITheme.createStyledButton("Exit", UITheme.DANGER);

        startButton.addActionListener(e -> frame.showScreen(MainFrame.WORD_SOURCE_SELECT));
        tutorialButton.addActionListener(e -> frame.showScreen(MainFrame.TUTORIAL));
        progressButton.addActionListener(e -> frame.showScreen(MainFrame.PROGRESS));
        rewardsButton.addActionListener(e -> frame.showScreen(MainFrame.REWARDS));
        settingsButton.addActionListener(e -> frame.showScreen(MainFrame.SETTINGS));
        helpButton.addActionListener(e -> frame.showScreen(MainFrame.HELP));
        customWordsButton.addActionListener(e -> frame.showScreen(MainFrame.CUSTOM_WORDS));
        exitButton.addActionListener(e -> System.exit(0));

        menuCard.add(startButton);
        menuCard.add(tutorialButton);
        menuCard.add(progressButton);
        menuCard.add(rewardsButton);
        menuCard.add(settingsButton);
        menuCard.add(helpButton);
        menuCard.add(customWordsButton);
        menuCard.add(exitButton);

        JPanel centerWrapper = new JPanel(new BorderLayout(24, 24));
        centerWrapper.setOpaque(false);
        centerWrapper.setBorder(new EmptyBorder(12, 0, 0, 0));
        centerWrapper.add(heroCard, BorderLayout.NORTH);

        JPanel lowerCenter = new JPanel(new GridBagLayout());
        lowerCenter.setOpaque(false);
        lowerCenter.add(menuCard);

        centerWrapper.add(lowerCenter, BorderLayout.CENTER);

        background.add(centerWrapper, BorderLayout.CENTER);
        add(background, BorderLayout.CENTER);
    }
}