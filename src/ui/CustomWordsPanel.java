package ui;

import model.WordRepository;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class CustomWordsPanel extends JPanel {
    private final MainFrame frame;
    private final WordRepository repository;

    private final JTextField promptField;
    private final JTextField answerField;
    private final JTextField hintField;
    private final JComboBox<String> levelBox;
    private final JLabel feedbackLabel;

    public CustomWordsPanel(MainFrame frame, WordRepository repository) {
        this.frame = frame;
        this.repository = repository;

        setLayout(new BorderLayout(18, 18));
        setBackground(UITheme.BACKGROUND);
        setBorder(new EmptyBorder(22, 22, 22, 22));

        JLabel title = UITheme.createTitleLabel("Add Your Own Words");
        JLabel subtitle = UITheme.createInfoLabel("Create custom spelling prompts for practice");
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
        mainCard.setLayout(new BorderLayout(18, 18));
        mainCard.setBorder(new EmptyBorder(24, 24, 24, 24));

        JPanel formPanel = new JPanel();
        formPanel.setOpaque(false);
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));

        promptField = new JTextField();
        answerField = new JTextField();
        hintField = new JTextField();

        UITheme.styleInputField(promptField);
        UITheme.styleInputField(answerField);
        UITheme.styleInputField(hintField);

        promptField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 54));
        answerField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 54));
        hintField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 54));

        levelBox = new JComboBox<>(new String[]{"Beginner", "Intermediate", "Advanced"});
        levelBox.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 15));
        levelBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));

        formPanel.add(createFieldGroup("Prompt", "Enter the clue or question", promptField));
        formPanel.add(Box.createVerticalStrut(14));
        formPanel.add(createFieldGroup("Answer", "Enter the correct spelling", answerField));
        formPanel.add(Box.createVerticalStrut(14));
        formPanel.add(createFieldGroup("Hint", "Add a short hint for the player", hintField));
        formPanel.add(Box.createVerticalStrut(14));
        formPanel.add(createFieldGroup("Level", "Choose a difficulty level", levelBox));

        JPanel sideInfo = UITheme.createBubblePanel(
                new Color(244, 250, 247), 24, new Insets(18, 18, 18, 18)
        );
        sideInfo.setLayout(new BoxLayout(sideInfo, BoxLayout.Y_AXIS));
        sideInfo.setPreferredSize(new Dimension(280, 0));

        JLabel infoTitle = UITheme.createSectionLabel("Tips");
        infoTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel infoText = new JLabel(
                "<html><div style='line-height:1.6; text-align:center;'>" +
                        "• Keep prompts clear and short.<br><br>" +
                        "• Use simple hints for younger players.<br><br>" +
                        "• Match the word difficulty to the selected level." +
                        "</div></html>",
                SwingConstants.CENTER
        );
        infoText.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 14));
        infoText.setForeground(UITheme.TEXT_MID);
        infoText.setAlignmentX(Component.CENTER_ALIGNMENT);

        sideInfo.add(infoTitle);
        sideInfo.add(Box.createVerticalStrut(14));
        sideInfo.add(infoText);
        sideInfo.add(Box.createVerticalGlue());

        JPanel center = new JPanel(new BorderLayout(18, 0));
        center.setOpaque(false);
        center.add(formPanel, BorderLayout.CENTER);
        center.add(sideInfo, BorderLayout.EAST);

        feedbackLabel = new JLabel(" ", SwingConstants.CENTER);
        feedbackLabel.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 16));
        feedbackLabel.setForeground(UITheme.TEXT_MID);

        JButton saveButton = UITheme.createStyledButton("Save Word", UITheme.SUCCESS);
        JButton backButton = UITheme.createStyledButton("Back", UITheme.SOFT_PURPLE);

        saveButton.addActionListener(e -> saveWord());
        backButton.addActionListener(e -> frame.showScreen(MainFrame.MAIN_MENU));

        JPanel buttonBar = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 0));
        buttonBar.setOpaque(false);
        buttonBar.add(saveButton);
        buttonBar.add(backButton);

        JPanel bottomArea = new JPanel();
        bottomArea.setOpaque(false);
        bottomArea.setLayout(new BoxLayout(bottomArea, BoxLayout.Y_AXIS));
        feedbackLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonBar.setAlignmentX(Component.CENTER_ALIGNMENT);
        bottomArea.add(feedbackLabel);
        bottomArea.add(Box.createVerticalStrut(10));
        bottomArea.add(buttonBar);

        mainCard.add(center, BorderLayout.CENTER);
        mainCard.add(bottomArea, BorderLayout.SOUTH);

        add(header, BorderLayout.NORTH);
        add(mainCard, BorderLayout.CENTER);
    }

    private JPanel createFieldGroup(String title, String helpText, JComponent field) {
        JPanel group = UITheme.createBubblePanel(
                new Color(247, 250, 255), 22, new Insets(14, 14, 14, 14)
        );
        group.setLayout(new BoxLayout(group, BoxLayout.Y_AXIS));
        group.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 17));
        titleLabel.setForeground(UITheme.TEXT_DARK);

        JLabel helpLabel = new JLabel(helpText);
        helpLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 13));
        helpLabel.setForeground(UITheme.TEXT_MID);

        field.setPreferredSize(new Dimension(300, 40));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        field.setMinimumSize(new Dimension(200, 40));

        group.add(titleLabel);
        group.add(Box.createVerticalStrut(4));
        group.add(helpLabel);
        group.add(Box.createVerticalStrut(10));
        group.add(field);

        return group;
    }

    private void saveWord() {
        String prompt = promptField.getText().trim();
        String answer = answerField.getText().trim();
        String hint = hintField.getText().trim();
        String level = (String) levelBox.getSelectedItem();

        if (prompt.isEmpty() || answer.isEmpty() || hint.isEmpty() || level == null) {
            feedbackLabel.setForeground(UITheme.DANGER);
            feedbackLabel.setText("Please fill in all fields.");
            return;
        }

        boolean saved = repository.addCustomWord(prompt, answer, hint, level);

        if (saved) {
            feedbackLabel.setForeground(UITheme.SUCCESS);
            feedbackLabel.setText("Word saved successfully!");

            promptField.setText("");
            answerField.setText("");
            hintField.setText("");
            levelBox.setSelectedIndex(0);
        } else {
            feedbackLabel.setForeground(UITheme.DANGER);
            feedbackLabel.setText("Could not save word.");
        }
    }
}
