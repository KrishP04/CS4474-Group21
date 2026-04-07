package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LevelSelectPanel extends JPanel {
    public LevelSelectPanel(MainFrame frame) {
        setLayout(new BorderLayout(15, 15));
        setBackground(UITheme.BACKGROUND);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = UITheme.createTitleLabel("Choose Your Level");

        JPanel card = UITheme.createCardPanel();
        card.setLayout(new GridLayout(3, 1, 15, 15));
        card.setBorder(new EmptyBorder(25, 25, 25, 25));

        JButton beginner = UITheme.createStyledButton("Beginner", UITheme.SUCCESS);
        JButton intermediate = UITheme.createStyledButton("Intermediate", new Color(255, 193, 7));
        JButton advanced = UITheme.createStyledButton("Advanced", UITheme.PRIMARY);

        beginner.addActionListener(e -> frame.selectLevel("Beginner"));
        intermediate.addActionListener(e -> frame.selectLevel("Intermediate"));
        advanced.addActionListener(e -> frame.selectLevel("Advanced"));

        card.add(beginner);
        card.add(intermediate);
        card.add(advanced);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);
        card.setPreferredSize(new Dimension(430, 300));
        centerPanel.add(card);

        JButton backButton = UITheme.createStyledButton("Back", UITheme.SOFT_PURPLE);
        backButton.addActionListener(e -> frame.showScreen(MainFrame.WORD_SOURCE_SELECT));

        JPanel bottomPanel = new JPanel();
        bottomPanel.setOpaque(false);
        bottomPanel.add(backButton);

        add(title, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }
}