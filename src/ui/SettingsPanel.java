package ui;

import model.GameSession;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class SettingsPanel extends JPanel {
    private final GameSession session;

    private final JCheckBox soundToggle;
    private final JComboBox<String> themeBox;

    public SettingsPanel(MainFrame frame, GameSession session) {
        this.session = session;

        setLayout(new BorderLayout(18, 18));
        setBackground(UITheme.BACKGROUND);
        setBorder(new EmptyBorder(22, 22, 22, 22));

        soundToggle = new JCheckBox();
        soundToggle.setSelected(session.isSoundEnabled());
        soundToggle.setOpaque(false);
        soundToggle.setCursor(new Cursor(Cursor.HAND_CURSOR));

        themeBox = new JComboBox<>(new String[]{"Default", "Ocean", "Forest", "Candy"});
        themeBox.setSelectedItem(session.getTheme());
        themeBox.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 15));
        themeBox.setPreferredSize(new Dimension(170, 38));

        JLabel title = UITheme.createTitleLabel("Settings");
        JLabel subtitle = UITheme.createInfoLabel("Customize your game experience");

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        header.add(title);
        header.add(Box.createVerticalStrut(4));
        header.add(subtitle);

        JPanel content = new JPanel(new GridLayout(1, 2, 18, 18));
        content.setOpaque(false);

        JPanel leftCard = UITheme.createCardPanel();
        leftCard.setLayout(new BoxLayout(leftCard, BoxLayout.Y_AXIS));
        leftCard.setBorder(new EmptyBorder(24, 24, 24, 24));

        JLabel preferencesTitle = UITheme.createSectionLabel("Preferences");
        preferencesTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel preferencesInfo = new JLabel("Adjust sound and visual theme");
        preferencesInfo.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 15));
        preferencesInfo.setForeground(UITheme.TEXT_MID);
        preferencesInfo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel soundRow = createCompactSettingRow("Enable Sound", soundToggle);
        JPanel themeRow = createCompactSettingRow("Choose Theme", themeBox);

        JPanel noteCard = UITheme.createBubblePanel(
                new Color(248, 251, 255), 20, new Insets(14, 16, 14, 16)
        );
        noteCard.setLayout(new BorderLayout());
        noteCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));
        noteCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel note = new JLabel(
                "<html><div style='line-height:1.4;'>Changes here affect the game screen appearance and sound feedback.</div></html>"
        );
        note.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 14));
        note.setForeground(UITheme.TEXT_MID);
        noteCard.add(note, BorderLayout.CENTER);

        leftCard.add(preferencesTitle);
        leftCard.add(Box.createVerticalStrut(6));
        leftCard.add(preferencesInfo);
        leftCard.add(Box.createVerticalStrut(18));
        leftCard.add(soundRow);
        leftCard.add(Box.createVerticalStrut(14));
        leftCard.add(themeRow);
        leftCard.add(Box.createVerticalStrut(14));
        leftCard.add(noteCard);
        leftCard.add(Box.createVerticalGlue());

        JPanel rightCard = UITheme.createCardPanel();
        rightCard.setLayout(new BoxLayout(rightCard, BoxLayout.Y_AXIS));
        rightCard.setBorder(new EmptyBorder(24, 24, 24, 24));

        JLabel previewTitle = UITheme.createSectionLabel("Preview");
        previewTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel previewInfo = new JLabel("Your helper on the game screen");
        previewInfo.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 15));
        previewInfo.setForeground(UITheme.TEXT_MID);
        previewInfo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel previewBubble = UITheme.createBubblePanel(
                new Color(243, 248, 255), 28, new Insets(24, 24, 24, 24)
        );
        previewBubble.setLayout(new BoxLayout(previewBubble, BoxLayout.Y_AXIS));
        previewBubble.setAlignmentX(Component.CENTER_ALIGNMENT);
        previewBubble.setMaximumSize(new Dimension(320, 260));

        JLabel star = new JLabel("★", SwingConstants.CENTER);
        star.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 62));
        star.setForeground(UITheme.PRIMARY);
        star.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel coachLabel = new JLabel("Star Coach", SwingConstants.CENTER);
        coachLabel.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 26));
        coachLabel.setForeground(UITheme.TEXT_DARK);
        coachLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel coachText = new JLabel(
                "<html><div style='text-align:center; line-height:1.5;'>A bright and cheerful helper that celebrates correct answers and reacts when you make mistakes.</div></html>",
                SwingConstants.CENTER
        );
        coachText.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 14));
        coachText.setForeground(UITheme.TEXT_MID);
        coachText.setAlignmentX(Component.CENTER_ALIGNMENT);

        previewBubble.add(star);
        previewBubble.add(Box.createVerticalStrut(10));
        previewBubble.add(coachLabel);
        previewBubble.add(Box.createVerticalStrut(10));
        previewBubble.add(coachText);

        rightCard.add(previewTitle);
        rightCard.add(Box.createVerticalStrut(6));
        rightCard.add(previewInfo);
        rightCard.add(Box.createVerticalStrut(24));
        rightCard.add(previewBubble);
        rightCard.add(Box.createVerticalGlue());

        content.add(leftCard);
        content.add(rightCard);

        JButton saveButton = UITheme.createStyledButton("Save", UITheme.SUCCESS);
        JButton backButton = UITheme.createStyledButton("Back", UITheme.SOFT_PURPLE);

        saveButton.addActionListener(e -> {
            session.setSoundEnabled(soundToggle.isSelected());
            session.setTheme((String) themeBox.getSelectedItem());
            JOptionPane.showMessageDialog(this, "Settings saved!");
        });

        backButton.addActionListener(e -> frame.showScreen(MainFrame.MAIN_MENU));

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 0));
        bottom.setOpaque(false);
        bottom.add(saveButton);
        bottom.add(backButton);

        add(header, BorderLayout.NORTH);
        add(content, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
    }

    private JPanel createCompactSettingRow(String title, JComponent control) {
        JPanel row = UITheme.createBubblePanel(
                new Color(247, 250, 255), 20, new Insets(16, 18, 16, 18)
        );
        row.setLayout(new BorderLayout(16, 10));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 84));
        row.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel label = new JLabel(title);
        label.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 18));
        label.setForeground(UITheme.TEXT_DARK);

        row.add(label, BorderLayout.WEST);
        row.add(control, BorderLayout.EAST);

        return row;
    }
}