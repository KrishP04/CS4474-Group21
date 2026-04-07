package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class WordSourceSelectPanel extends JPanel {
    public WordSourceSelectPanel(MainFrame frame) {
        setLayout(new BorderLayout(15, 15));
        setBackground(UITheme.BACKGROUND);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = UITheme.createTitleLabel("Choose a Word Source");

        JPanel card = UITheme.createCardPanel();
        card.setLayout(new GridLayout(3, 1, 15, 15));
        card.setBorder(new EmptyBorder(25, 25, 25, 25));

        JButton builtInButton = UITheme.createStyledButton("Built-in Word Bank", UITheme.PRIMARY);
        JButton customButton = UITheme.createStyledButton("Custom Word List", UITheme.SECONDARY);
        JButton addWordsButton = UITheme.createStyledButton("Add Your Own Words", UITheme.SUCCESS);

        builtInButton.addActionListener(e -> frame.selectWordSource("BuiltIn"));
        customButton.addActionListener(e -> frame.selectWordSource("Custom"));
        addWordsButton.addActionListener(e -> frame.showScreen(MainFrame.CUSTOM_WORDS));

        card.add(builtInButton);
        card.add(customButton);
        card.add(addWordsButton);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);
        card.setPreferredSize(new Dimension(430, 300));
        centerPanel.add(card);

        JButton backButton = UITheme.createStyledButton("Home", UITheme.SOFT_PURPLE);
        backButton.addActionListener(e -> frame.showScreen(MainFrame.MAIN_MENU));

        JPanel bottomPanel = new JPanel();
        bottomPanel.setOpaque(false);
        bottomPanel.add(backButton);

        add(title, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }
}
