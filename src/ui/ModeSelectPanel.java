package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ModeSelectPanel extends JPanel {
    public ModeSelectPanel(MainFrame frame) {
        setLayout(new BorderLayout(15, 15));
        setBackground(UITheme.BACKGROUND);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = UITheme.createTitleLabel("Choose a Game Mode");

        JPanel card = UITheme.createCardPanel();
        card.setLayout(new GridLayout(4, 1, 15, 15));
        card.setBorder(new EmptyBorder(25, 25, 25, 25));

        JButton classicButton = UITheme.createStyledButton("Classic Spell", UITheme.PRIMARY);
        JButton scrambleButton = UITheme.createStyledButton("Unscramble", UITheme.SECONDARY);
        JButton missingButton = UITheme.createStyledButton("Missing Letters", UITheme.SUCCESS);
        JButton multipleChoiceButton = UITheme.createStyledButton("Multiple Choice", UITheme.SOFT_PURPLE);

        classicButton.addActionListener(e -> frame.startGameForMode("Classic"));
        scrambleButton.addActionListener(e -> frame.startGameForMode("Unscramble"));
        missingButton.addActionListener(e -> frame.startGameForMode("MissingLetters"));
        multipleChoiceButton.addActionListener(e -> frame.startGameForMode("MultipleChoice"));

        card.add(classicButton);
        card.add(scrambleButton);
        card.add(missingButton);
        card.add(multipleChoiceButton);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);
        card.setPreferredSize(new Dimension(420, 320));
        centerPanel.add(card);

        JButton backButton = UITheme.createStyledButton("Back", UITheme.SOFT_PURPLE);
        backButton.addActionListener(e -> frame.showScreen(MainFrame.LEVEL_SELECT));

        JPanel bottomPanel = new JPanel();
        bottomPanel.setOpaque(false);
        bottomPanel.add(backButton);

        add(title, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }
}