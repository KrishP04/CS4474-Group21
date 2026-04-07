package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class SplashPanel extends JPanel {
    public SplashPanel(MainFrame frame) {
        setLayout(new BorderLayout());
        setBackground(UITheme.BACKGROUND);
        setBorder(new EmptyBorder(40, 40, 40, 40));

        JLabel title = UITheme.createTitleLabel("Spelling Adventure");
        JLabel subtitle = UITheme.createSubtitleLabel("A fun way to learn spelling!");

        JLabel mascot = new JLabel("★", SwingConstants.CENTER);
        mascot.setFont(new Font("Dialog", Font.BOLD, 80));
        mascot.setForeground(UITheme.SECONDARY);

        JButton continueButton = UITheme.createStyledButton("Start", UITheme.PRIMARY);
        continueButton.addActionListener(e -> frame.showScreen(MainFrame.MAIN_MENU));

        JPanel centerPanel = new JPanel(new GridLayout(3, 1, 20, 20));
        centerPanel.setOpaque(false);
        centerPanel.add(title);
        centerPanel.add(subtitle);
        centerPanel.add(mascot);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setOpaque(false);
        bottomPanel.add(continueButton);

        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }
}