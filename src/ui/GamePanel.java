package ui;

import model.GameSession;
import model.Word;
import model.WordRepository;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GamePanel extends JPanel {
    private final MainFrame frame;
    private final GameSession session;
    private final WordRepository repository;

    private List<Word> currentWords;
    private int currentIndex;
    private int attemptsForCurrentWord;
    private boolean hintUsedForCurrentWord;
    private boolean wordAlreadySolved;

    private final JLabel levelLabel;
    private final JLabel modeLabel;
    private final JLabel scoreLabel;
    private final JLabel starsLabel;
    private final JLabel streakLabel;

    private final JLabel modeVisualLabel;
    private final JLabel promptLabel;
    private final JLabel feedbackLabel;
    private final JLabel mascotLabel;

    private final JTextField answerField;
    private final JProgressBar progressBar;

    private final JPanel choicePanel;
    private final JPanel choiceWrapper;
    private final JButton choiceButton1;
    private final JButton choiceButton2;
    private final JButton choiceButton3;
    private final JButton choiceButton4;

    private final JPanel sidePanel;
    private final JLabel sideMascotLabel;
    private final JLabel sideTipLabel;
    private final JLabel sideRewardLabel;

    private final JPanel centerCard;
    private final JButton submitButton;
    private final JButton nextButton;

    private final ConfettiOverlay confettiOverlay;

    private String selectedChoice;
    private String missingLettersAnswer;

    public GamePanel(MainFrame frame, GameSession session, WordRepository repository) {
        this.frame = frame;
        this.session = session;
        this.repository = repository;

        setLayout(new BorderLayout(18, 18));
        setBackground(new Color(232, 244, 252));
        setBorder(new EmptyBorder(18, 18, 18, 18));

        levelLabel = createStatValueLabel("Beginner");
        modeLabel = createStatValueLabel("Classic");
        scoreLabel = createStatValueLabel("0/0");
        starsLabel = createStatValueLabel("0");
        streakLabel = createStatValueLabel("0 | 0");

        JPanel topContainer = new JPanel();
        topContainer.setOpaque(false);
        topContainer.setLayout(new BoxLayout(topContainer, BoxLayout.Y_AXIS));

        JPanel statsCard = UITheme.createCardPanel();
        statsCard.setLayout(new GridLayout(1, 5, 12, 12));
        statsCard.setBorder(new EmptyBorder(16, 18, 16, 18));

        statsCard.add(createStatBox("Level", levelLabel));
        statsCard.add(createStatBox("Mode", modeLabel));
        statsCard.add(createStatBox("Score", scoreLabel));
        statsCard.add(createStatBox("Stars", starsLabel));
        statsCard.add(createStatBox("Streak | Best", streakLabel));

        progressBar = new JProgressBar();
        progressBar.setStringPainted(true);
        progressBar.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 17));
        progressBar.setForeground(UITheme.PRIMARY);
        progressBar.setBackground(new Color(220, 232, 245));
        progressBar.setBorder(BorderFactory.createEmptyBorder());
        progressBar.setPreferredSize(new Dimension(100, 30));

        JPanel progressWrap = UITheme.createBubblePanel(new Color(245, 250, 255), 24, new Insets(10, 14, 10, 14));
        progressWrap.setLayout(new BorderLayout());
        progressWrap.add(progressBar, BorderLayout.CENTER);

        topContainer.add(statsCard);
        topContainer.add(Box.createVerticalStrut(10));
        topContainer.add(progressWrap);

        modeVisualLabel = new JLabel("✏", SwingConstants.CENTER);
        modeVisualLabel.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 62));
        modeVisualLabel.setForeground(UITheme.PRIMARY);

        promptLabel = new JLabel("Prompt will appear here.", SwingConstants.CENTER);
        promptLabel.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 28));
        promptLabel.setForeground(UITheme.TEXT_DARK);

        answerField = new JTextField(20);
        answerField.setHorizontalAlignment(JTextField.CENTER);
        answerField.setMaximumSize(new Dimension(760, 64));
        UITheme.styleInputField(answerField);

        feedbackLabel = new JLabel(" ", SwingConstants.CENTER);
        feedbackLabel.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 22));
        feedbackLabel.setForeground(UITheme.TEXT_MID);

        mascotLabel = new JLabel("Spell the word carefully!", SwingConstants.CENTER);
        mascotLabel.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 19));
        mascotLabel.setForeground(UITheme.TEXT_DARK);

        choicePanel = new JPanel(new GridLayout(2, 2, 18, 18));
        choicePanel.setOpaque(false);

        choiceButton1 = new JButton();
        choiceButton2 = new JButton();
        choiceButton3 = new JButton();
        choiceButton4 = new JButton();

        styleChoiceButton(choiceButton1);
        styleChoiceButton(choiceButton2);
        styleChoiceButton(choiceButton3);
        styleChoiceButton(choiceButton4);

        choiceButton1.addActionListener(e -> selectChoice(choiceButton1));
        choiceButton2.addActionListener(e -> selectChoice(choiceButton2));
        choiceButton3.addActionListener(e -> selectChoice(choiceButton3));
        choiceButton4.addActionListener(e -> selectChoice(choiceButton4));

        choicePanel.add(choiceButton1);
        choicePanel.add(choiceButton2);
        choicePanel.add(choiceButton3);
        choicePanel.add(choiceButton4);

        choiceWrapper = new JPanel(new BorderLayout());
        choiceWrapper.setOpaque(false);
        choiceWrapper.setBorder(new EmptyBorder(4, 12, 4, 12));
        choiceWrapper.setMaximumSize(new Dimension(820, 250));
        choiceWrapper.add(choicePanel, BorderLayout.CENTER);

        submitButton = UITheme.createStyledButton("Check Answer", UITheme.PRIMARY);
        JButton hintButton = UITheme.createStyledButton("Hint", UITheme.SECONDARY);
        nextButton = UITheme.createStyledButton("Next Word", UITheme.SUCCESS);
        JButton homeButton = UITheme.createStyledButton("Home", UITheme.SOFT_PURPLE);

        submitButton.addActionListener(e -> checkAnswer());
        hintButton.addActionListener(e -> showHint());
        nextButton.addActionListener(e -> nextWord());
        homeButton.addActionListener(e -> frame.showScreen(MainFrame.MAIN_MENU));

        centerCard = UITheme.createCardPanel();
        centerCard.setLayout(new BorderLayout(18, 18));
        centerCard.setBorder(new EmptyBorder(24, 24, 24, 24));

        confettiOverlay = new ConfettiOverlay();

        JPanel centerContent = new JPanel();
        centerContent.setOpaque(false);
        centerContent.setLayout(new BoxLayout(centerContent, BoxLayout.Y_AXIS));

        JPanel iconBubble = UITheme.createBubblePanel(new Color(239, 246, 255), 26, new Insets(16, 20, 16, 20));
        iconBubble.setLayout(new BorderLayout());
        iconBubble.setMaximumSize(new Dimension(200, 100));
        modeVisualLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        iconBubble.add(modeVisualLabel, BorderLayout.CENTER);
        iconBubble.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel promptBubble = UITheme.createBubblePanel(new Color(245, 248, 255), 28, new Insets(18, 20, 18, 20));
        promptBubble.setLayout(new BorderLayout());
        promptBubble.setMaximumSize(new Dimension(820, 120));
        promptBubble.add(promptLabel, BorderLayout.CENTER);
        promptBubble.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel feedbackBubble = UITheme.createBubblePanel(new Color(248, 251, 255), 24, new Insets(14, 18, 14, 18));
        feedbackBubble.setLayout(new BorderLayout());
        feedbackBubble.setMaximumSize(new Dimension(760, 70));
        feedbackBubble.add(feedbackLabel, BorderLayout.CENTER);
        feedbackBubble.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel coachBubble = UITheme.createBubblePanel(new Color(244, 250, 247), 24, new Insets(14, 18, 14, 18));
        coachBubble.setLayout(new BorderLayout());
        coachBubble.setMaximumSize(new Dimension(760, 65));
        coachBubble.add(mascotLabel, BorderLayout.CENTER);
        coachBubble.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel buttonRow = new JPanel(new GridLayout(1, 4, 14, 14));
        buttonRow.setOpaque(false);
        buttonRow.add(submitButton);
        buttonRow.add(hintButton);
        buttonRow.add(nextButton);
        buttonRow.add(homeButton);

        centerContent.add(iconBubble);
        centerContent.add(Box.createVerticalStrut(16));
        centerContent.add(promptBubble);
        centerContent.add(Box.createVerticalStrut(18));
        centerContent.add(answerField);
        centerContent.add(Box.createVerticalStrut(10));
        centerContent.add(choiceWrapper);
        centerContent.add(Box.createVerticalStrut(16));
        centerContent.add(feedbackBubble);
        centerContent.add(Box.createVerticalStrut(10));
        centerContent.add(coachBubble);

        centerCard.add(centerContent, BorderLayout.CENTER);
        centerCard.add(buttonRow, BorderLayout.SOUTH);

        JLayeredPane layeredCenter = new JLayeredPane();
        layeredCenter.setOpaque(false);
        layeredCenter.setPreferredSize(new Dimension(760, 560));

        layeredCenter.add(centerCard, JLayeredPane.DEFAULT_LAYER);
        layeredCenter.add(confettiOverlay, JLayeredPane.PALETTE_LAYER);

        layeredCenter.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent e) {
                centerCard.setBounds(0, 0, layeredCenter.getWidth(), layeredCenter.getHeight());
                confettiOverlay.setBounds(0, 0, layeredCenter.getWidth(), layeredCenter.getHeight());
            }
        });

        sidePanel = UITheme.createCardPanel();
        sidePanel.setLayout(new BoxLayout(sidePanel, BoxLayout.Y_AXIS));
        sidePanel.setBorder(new EmptyBorder(22, 18, 22, 18));
        sidePanel.setPreferredSize(new Dimension(250, 0));

        JLabel sideTitle = new JLabel("Coach", SwingConstants.CENTER);
        sideTitle.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 26));
        sideTitle.setForeground(UITheme.TEXT_DARK);
        sideTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel mascotCircle = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(240, 247, 255));
                g2.fillOval(0, 0, getWidth(), getHeight());
                g2.setColor(new Color(210, 223, 242));
                g2.setStroke(new BasicStroke(2f));
                g2.drawOval(1, 1, getWidth() - 3, getHeight() - 3);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        mascotCircle.setOpaque(false);
        mascotCircle.setPreferredSize(new Dimension(150, 150));
        mascotCircle.setMaximumSize(new Dimension(150, 150));
        mascotCircle.setMinimumSize(new Dimension(150, 150));
        mascotCircle.setLayout(new GridBagLayout());
        mascotCircle.setAlignmentX(Component.CENTER_ALIGNMENT);

        sideMascotLabel = new JLabel("★", SwingConstants.CENTER);
        sideMascotLabel.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 68));
        sideMascotLabel.setForeground(UITheme.PRIMARY);
        mascotCircle.add(sideMascotLabel);

        JLabel mascotNameLabel = new JLabel("Helper", SwingConstants.CENTER);
        mascotNameLabel.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 18));
        mascotNameLabel.setForeground(UITheme.TEXT_MID);
        mascotNameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        sideTipLabel = new JLabel(
                "<html><div style='text-align:center;'>Look carefully and complete the blanks.</div></html>",
                SwingConstants.CENTER
        );
        sideTipLabel.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 16));
        sideTipLabel.setForeground(UITheme.TEXT_DARK);

        JPanel sideTipCard = UITheme.createBubblePanel(
                new Color(241, 246, 255), 22, new Insets(14, 14, 14, 14)
        );
        sideTipCard.setLayout(new BorderLayout());
        sideTipCard.setMaximumSize(new Dimension(210, 110));
        sideTipCard.setAlignmentX(Component.CENTER_ALIGNMENT);
        sideTipCard.add(sideTipLabel, BorderLayout.CENTER);

        sideRewardLabel = new JLabel(
                "<html><div style='text-align:center;'>Finish the level to unlock rewards and badges.</div></html>",
                SwingConstants.CENTER
        );
        sideRewardLabel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 15));
        sideRewardLabel.setForeground(UITheme.TEXT_MID);

        JPanel sideRewardCard = UITheme.createBubblePanel(
                new Color(244, 250, 247), 22, new Insets(14, 14, 14, 14)
        );
        sideRewardCard.setLayout(new BorderLayout());
        sideRewardCard.setMaximumSize(new Dimension(210, 115));
        sideRewardCard.setAlignmentX(Component.CENTER_ALIGNMENT);
        sideRewardCard.add(sideRewardLabel, BorderLayout.CENTER);

        JPanel miniProgressCard = UITheme.createBubblePanel(
                new Color(255, 247, 235), 22, new Insets(12, 14, 12, 14)
        );
        miniProgressCard.setLayout(new BoxLayout(miniProgressCard, BoxLayout.Y_AXIS));
        miniProgressCard.setMaximumSize(new Dimension(210, 90));
        miniProgressCard.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel miniProgressTitle = new JLabel("Goal", SwingConstants.CENTER);
        miniProgressTitle.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 15));
        miniProgressTitle.setForeground(UITheme.SECONDARY);
        miniProgressTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel miniProgressText = new JLabel(
                "<html><div style='text-align:center;'>Earn stars and finish all words!</div></html>",
                SwingConstants.CENTER
        );
        miniProgressText.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 14));
        miniProgressText.setForeground(UITheme.TEXT_DARK);
        miniProgressText.setAlignmentX(Component.CENTER_ALIGNMENT);

        miniProgressCard.add(miniProgressTitle);
        miniProgressCard.add(Box.createVerticalStrut(6));
        miniProgressCard.add(miniProgressText);

        sidePanel.add(sideTitle);
        sidePanel.add(Box.createVerticalStrut(14));
        sidePanel.add(mascotCircle);
        sidePanel.add(Box.createVerticalStrut(10));
        sidePanel.add(mascotNameLabel);
        sidePanel.add(Box.createVerticalStrut(18));
        sidePanel.add(sideTipCard);
        sidePanel.add(Box.createVerticalStrut(12));
        sidePanel.add(sideRewardCard);
        sidePanel.add(Box.createVerticalStrut(12));
        sidePanel.add(miniProgressCard);
        sidePanel.add(Box.createVerticalGlue());

        JPanel mainArea = new JPanel(new BorderLayout(18, 0));
        mainArea.setOpaque(false);
        mainArea.add(layeredCenter, BorderLayout.CENTER);
        mainArea.add(sidePanel, BorderLayout.EAST);

        add(topContainer, BorderLayout.NORTH);
        add(mainArea, BorderLayout.CENTER);
    }

    private JPanel createStatBox(String title, JLabel valueLabel) {
        JPanel box = UITheme.createBubblePanel(new Color(244, 248, 255), 24, new Insets(10, 10, 10, 10));
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 15));
        titleLabel.setForeground(UITheme.TEXT_MID);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        valueLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        box.add(titleLabel);
        box.add(Box.createVerticalStrut(6));
        box.add(valueLabel);
        return box;
    }

    private JLabel createStatValueLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 24));
        label.setForeground(UITheme.TEXT_DARK);
        return label;
    }

    public void loadLevelAndMode(String level, String mode) {
        currentWords = repository.getWordsBySourceAndLevel(session.getWordSource(), level);
        currentIndex = 0;
        attemptsForCurrentWord = 0;
        hintUsedForCurrentWord = false;
        wordAlreadySolved = false;
        selectedChoice = null;
        missingLettersAnswer = "";

        levelLabel.setText(level);
        modeLabel.setText(mode);
        answerField.setText("");
        feedbackLabel.setText(" ");

        if (currentWords != null && !currentWords.isEmpty()) {
            progressBar.setMaximum(currentWords.size());
        } else {
            progressBar.setMaximum(1);
        }

        updateInputMode();
        updateModeVisuals();
        applyModeTheme();
        updateTopInfo();
        showCurrentWord();
    }

    private void showCurrentWord() {
        if (currentWords == null || currentWords.isEmpty()) {
            promptLabel.setText("No words available.");
            progressBar.setValue(0);
            progressBar.setString("No words available");
            return;
        }

        if (currentIndex >= currentWords.size()) {
            progressBar.setValue(currentWords.size());
            progressBar.setString("Level Complete!");
            session.markLevelChampion();
            SoundPlayer.playCelebrate(session.isSoundEnabled());
            frame.showLevelCompleteScreen();
            return;
        }

        Word currentWord = currentWords.get(currentIndex);

        attemptsForCurrentWord = 0;
        hintUsedForCurrentWord = false;
        wordAlreadySolved = false;
        selectedChoice = null;
        missingLettersAnswer = "";

        updateInputMode();
        updateModeVisuals();
        applyModeTheme();
        resetChoiceButtonStyles();

        sideMascotLabel.setText(getMascotSymbol());

        String mode = session.getMode();
        if ("Unscramble".equals(mode)) {
            promptLabel.setText("<html><div style='text-align:center;'>Unscramble this word:<br><b>" +
                    scramble(currentWord.getAnswer()) + "</b></div></html>");
        } else if ("MissingLetters".equals(mode)) {
            promptLabel.setText("<html><div style='text-align:center;'>Complete the missing letters:<br><b>" +
                    hideLetters(currentWord.getAnswer()) + "</b></div></html>");
        } else if ("MultipleChoice".equals(mode)) {
            promptLabel.setText("<html><div style='text-align:center;'>" +
                    currentWord.getPrompt() + "</div></html>");
            loadMultipleChoiceOptions(currentWord);
        } else {
            promptLabel.setText("<html><div style='text-align:center;'>" +
                    currentWord.getPrompt() + "</div></html>");
        }

        answerField.setText("");
        feedbackLabel.setText("Let's begin!");
        progressBar.setValue(currentIndex);
        progressBar.setString("Word " + (currentIndex + 1) + " of " + currentWords.size());

        submitButton.setEnabled(!"MultipleChoice".equals(session.getMode()));
        centerCard.revalidate();
        centerCard.repaint();
    }

    private void checkAnswer() {
        if ("MultipleChoice".equals(session.getMode())) {
            if (selectedChoice == null || selectedChoice.isBlank()) {
                feedbackLabel.setForeground(UITheme.SOFT_PURPLE);
                feedbackLabel.setText("Choose one of the answers first.");
                mascotLabel.setText("Pick an option to continue.");
                return;
            }
            handleChoice(selectedChoice);
            return;
        }

        if (currentWords == null || currentIndex >= currentWords.size()) {
            return;
        }

        if (wordAlreadySolved) {
            feedbackLabel.setForeground(UITheme.SOFT_PURPLE);
            feedbackLabel.setText("Press Next Word to continue.");
            mascotLabel.setText("Let's move to the next word.");
            return;
        }

        String userAnswer = answerField.getText().trim().toLowerCase();
        String correctAnswer;

        if ("MissingLetters".equals(session.getMode())) {
            correctAnswer = missingLettersAnswer == null ? "" : missingLettersAnswer.toLowerCase();
        } else {
            correctAnswer = currentWords.get(currentIndex).getAnswer().toLowerCase();
        }

        if (userAnswer.isEmpty()) {
            feedbackLabel.setForeground(UITheme.DANGER);
            feedbackLabel.setText("Type an answer first.");
            mascotLabel.setText("You need to type something in the box.");
            animateWrongFeedback();
            return;
        }

        attemptsForCurrentWord++;
        boolean correct = userAnswer.equals(correctAnswer);

        if (correct) {
            wordAlreadySolved = true;
            session.recordCorrectAnswer();

            int starsForThisWord = (!hintUsedForCurrentWord && attemptsForCurrentWord == 1) ? 3 : 1;
            if (starsForThisWord == 3) {
                session.markPerfectStart();
            }
            session.addStars(starsForThisWord);

            feedbackLabel.setForeground(UITheme.SUCCESS);
            feedbackLabel.setText("Correct! You earned " + starsForThisWord + " star(s).");
            mascotLabel.setText("Amazing job. Keep going!");
            sideMascotLabel.setText("★");

            SoundPlayer.playCorrect(session.isSoundEnabled());
            confettiOverlay.burst();
            animateCorrectFeedback();
            updateTopInfo();
            autoAdvanceAfterSuccess();
        } else {
            session.recordWrongAnswer();
            feedbackLabel.setForeground(UITheme.DANGER);
            feedbackLabel.setText("Not quite. Try again or use a hint.");
            mascotLabel.setText("You are close. Give it another try.");
            sideMascotLabel.setText("!");

            SoundPlayer.playWrong(session.isSoundEnabled());
            animateWrongFeedback();
            updateTopInfo();
        }
    }

    private void selectChoice(JButton selectedButton) {
        if (currentWords == null || currentIndex >= currentWords.size() || wordAlreadySolved) {
            return;
        }

        resetChoiceButtonStyles();
        selectedChoice = selectedButton.getText();

        selectedButton.setBackground(new Color(232, 240, 255));
        selectedButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 120, 200), 3, true),
                new EmptyBorder(18, 18, 18, 18)
        ));

        submitButton.setEnabled(true);
        feedbackLabel.setForeground(UITheme.SOFT_PURPLE);
        feedbackLabel.setText("Choice selected. Press Check Answer.");
        mascotLabel.setText("Looks good. Now check your answer.");
    }

    private void handleChoice(String selectedAnswer) {
        if (currentWords == null || currentIndex >= currentWords.size()) {
            return;
        }

        if (wordAlreadySolved) {
            feedbackLabel.setForeground(UITheme.SOFT_PURPLE);
            feedbackLabel.setText("Press Next Word to continue.");
            mascotLabel.setText("Let's move on.");
            return;
        }

        attemptsForCurrentWord++;

        String correctAnswer = currentWords.get(currentIndex).getAnswer().toLowerCase();
        boolean correct = selectedAnswer.trim().toLowerCase().equals(correctAnswer);

        JButton selectedButton = getChoiceButtonByText(selectedAnswer);
        JButton correctButton = getChoiceButtonByText(currentWords.get(currentIndex).getAnswer());

        if (correct) {
            wordAlreadySolved = true;
            session.recordCorrectAnswer();

            int starsForThisWord = (!hintUsedForCurrentWord && attemptsForCurrentWord == 1) ? 3 : 1;
            if (starsForThisWord == 3) {
                session.markPerfectStart();
            }
            session.addStars(starsForThisWord);

            if (selectedButton != null) {
                selectedButton.setBackground(new Color(220, 255, 220));
                selectedButton.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(76, 175, 80), 3, true),
                        new EmptyBorder(18, 18, 18, 18)
                ));
            }

            disableChoiceButtons();

            feedbackLabel.setForeground(UITheme.SUCCESS);
            feedbackLabel.setText("Great choice! You earned " + starsForThisWord + " star(s).");
            mascotLabel.setText("Excellent! That was the right answer.");
            sideMascotLabel.setText("★");

            SoundPlayer.playCorrect(session.isSoundEnabled());
            confettiOverlay.burst();
            animateCorrectFeedback();
            updateTopInfo();
            autoAdvanceAfterSuccess();
        } else {
            session.recordWrongAnswer();

            if (selectedButton != null) {
                selectedButton.setBackground(new Color(255, 230, 230));
                selectedButton.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(220, 80, 80), 3, true),
                        new EmptyBorder(18, 18, 18, 18)
                ));
            }

            if (correctButton != null) {
                correctButton.setBackground(new Color(220, 255, 220));
                correctButton.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(76, 175, 80), 3, true),
                        new EmptyBorder(18, 18, 18, 18)
                ));
            }

            disableChoiceButtons();

            feedbackLabel.setForeground(UITheme.DANGER);
            feedbackLabel.setText("Not quite. The correct answer is highlighted.");
            mascotLabel.setText("Nice try. Watch the correct answer.");
            sideMascotLabel.setText("!");

            SoundPlayer.playWrong(session.isSoundEnabled());
            animateWrongFeedback();
            updateTopInfo();

            wordAlreadySolved = true;

            Timer timer = new Timer(1200, e -> nextWord());
            timer.setRepeats(false);
            timer.start();
        }
    }

    private void showHint() {
        if (currentWords == null || currentIndex >= currentWords.size()) {
            return;
        }

        if (wordAlreadySolved) {
            feedbackLabel.setForeground(UITheme.SOFT_PURPLE);
            feedbackLabel.setText("You already solved this word.");
            mascotLabel.setText("Press Next Word when you are ready.");
            return;
        }

        hintUsedForCurrentWord = true;
        feedbackLabel.setForeground(UITheme.SOFT_PURPLE);
        feedbackLabel.setText("Hint: " + currentWords.get(currentIndex).getHint());
        mascotLabel.setText("Here is a hint to help you.");
        sideMascotLabel.setText("?");

        SoundPlayer.playHint(session.isSoundEnabled());
        animateHintFeedback();
    }

    private void nextWord() {
        if (currentWords == null || currentWords.isEmpty()) {
            return;
        }

        if (!wordAlreadySolved && currentIndex < currentWords.size()) {
            feedbackLabel.setForeground(UITheme.DANGER);
            feedbackLabel.setText("Solve this word first before moving on.");
            mascotLabel.setText("Try this one before going ahead.");
            animateWrongFeedback();
            return;
        }

        currentIndex++;
        showCurrentWord();
        updateTopInfo();
    }

    private void autoAdvanceAfterSuccess() {
        Timer timer = new Timer(900, e -> {
            if (wordAlreadySolved) {
                nextWord();
            }
        });
        timer.setRepeats(false);
        timer.start();
    }

    private void updateTopInfo() {
        scoreLabel.setText(session.getCorrectAnswers() + "/" + session.getTotalQuestions());
        starsLabel.setText(String.valueOf(session.getStarsEarned()));
        streakLabel.setText(session.getCurrentStreak() + " | " + session.getBestStreak());
    }

    private void updateInputMode() {
        boolean multipleChoice = "MultipleChoice".equals(session.getMode());
        answerField.setVisible(!multipleChoice);
        choiceWrapper.setVisible(multipleChoice);
        submitButton.setVisible(true);

        centerCard.revalidate();
        centerCard.repaint();
    }

    private void updateModeVisuals() {
        String mode = session.getMode();

        if ("Classic".equals(mode)) {
            modeVisualLabel.setText("✏");
            mascotLabel.setText("Spell the word carefully.");
        } else if ("Unscramble".equals(mode)) {
            modeVisualLabel.setText("⇄");
            mascotLabel.setText("Put the letters in the correct order.");
        } else if ("MissingLetters".equals(mode)) {
            modeVisualLabel.setText("_ _");
            mascotLabel.setText("Fill in the missing letters.");
        } else if ("MultipleChoice".equals(mode)) {
            modeVisualLabel.setText("A B C");
            mascotLabel.setText("Choose the correct answer.");
        } else {
            modeVisualLabel.setText("★");
            mascotLabel.setText("Let's learn together.");
        }
    }

    private void applyModeTheme() {
        String mode = session.getMode();
        String chosenTheme = session.getTheme();

        Color pageBg = new Color(232, 244, 252);
        Color visualColor = UITheme.PRIMARY;
        String tipText = "Keep going and earn stars.";

        if ("Classic".equals(mode)) {
            pageBg = new Color(232, 244, 252);
            visualColor = UITheme.PRIMARY;
            tipText = "Spell carefully and build your streak.";
        } else if ("Unscramble".equals(mode)) {
            pageBg = new Color(255, 245, 228);
            visualColor = UITheme.SECONDARY;
            tipText = "Reorder the letters to find the word.";
        } else if ("MissingLetters".equals(mode)) {
            pageBg = new Color(234, 249, 239);
            visualColor = UITheme.SUCCESS;
            tipText = "Look carefully and complete the blanks.";
        } else if ("MultipleChoice".equals(mode)) {
            pageBg = new Color(245, 237, 252);
            visualColor = UITheme.SOFT_PURPLE;
            tipText = "Read the clue and pick the best answer.";
        }

        if ("Ocean".equals(chosenTheme)) {
            pageBg = new Color(220, 239, 255);
        } else if ("Forest".equals(chosenTheme)) {
            pageBg = new Color(230, 245, 233);
        } else if ("Candy".equals(chosenTheme)) {
            pageBg = new Color(255, 236, 246);
        }

        setBackground(pageBg);
        modeVisualLabel.setForeground(visualColor);
        sideMascotLabel.setForeground(visualColor);
        sideTipLabel.setText("<html><div style='text-align:center;'>" + tipText + "</div></html>");

        repaint();
    }

    private void loadMultipleChoiceOptions(Word currentWord) {
        List<String> options = new ArrayList<>();
        String correct = currentWord.getAnswer();
        options.add(correct);

        for (Word word : currentWords) {
            String candidate = word.getAnswer();
            if (!candidate.equalsIgnoreCase(correct) && options.size() < 4) {
                options.add(candidate);
            }
        }

        while (options.size() < 4) {
            options.add(correct + options.size());
        }

        Collections.shuffle(options);

        choiceButton1.setText(options.get(0));
        choiceButton2.setText(options.get(1));
        choiceButton3.setText(options.get(2));
        choiceButton4.setText(options.get(3));
    }

    private void styleChoiceButton(JButton button) {
        button.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 24));
        button.setForeground(UITheme.TEXT_DARK);
        button.setBackground(Color.WHITE);
        button.setFocusPainted(false);
        button.setContentAreaFilled(true);
        button.setOpaque(true);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 200, 220), 3, true),
                new EmptyBorder(18, 18, 18, 18)
        ));
        button.setHorizontalAlignment(SwingConstants.CENTER);
        button.setVerticalAlignment(SwingConstants.CENTER);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(280, 95));

        Color normalBg = Color.WHITE;
        Color hoverBg = new Color(240, 247, 255);

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                if (button.isEnabled()) {
                    button.setBackground(hoverBg);
                }
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                if (button.isEnabled()) {
                    if (selectedChoice == null || !button.getText().equals(selectedChoice)) {
                        button.setBackground(normalBg);
                    }
                }
            }
        });
    }

    private void resetChoiceButtonStyles() {
        JButton[] buttons = {choiceButton1, choiceButton2, choiceButton3, choiceButton4};

        for (JButton button : buttons) {
            button.setBackground(Color.WHITE);
            button.setForeground(UITheme.TEXT_DARK);
            button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(180, 200, 220), 3, true),
                    new EmptyBorder(18, 18, 18, 18)
            ));
            button.setEnabled(true);
        }
    }

    private JButton getChoiceButtonByText(String text) {
        JButton[] buttons = {choiceButton1, choiceButton2, choiceButton3, choiceButton4};

        for (JButton button : buttons) {
            if (button.getText().equalsIgnoreCase(text)) {
                return button;
            }
        }
        return null;
    }

    private void disableChoiceButtons() {
        choiceButton1.setEnabled(false);
        choiceButton2.setEnabled(false);
        choiceButton3.setEnabled(false);
        choiceButton4.setEnabled(false);
    }

    private void animateCorrectFeedback() {
        Color original = centerCard.getBackground();
        centerCard.setBackground(new Color(232, 255, 238));

        Timer timer = new Timer(260, e -> centerCard.setBackground(original));
        timer.setRepeats(false);
        timer.start();
    }

    private void animateWrongFeedback() {
        Point originalLocation = centerCard.getLocation();
        Timer timer = new Timer(35, null);

        final int[] count = {0};
        timer.addActionListener(e -> {
            int offset = (count[0] % 2 == 0) ? 6 : -6;
            centerCard.setLocation(originalLocation.x + offset, originalLocation.y);

            count[0]++;
            if (count[0] >= 6) {
                centerCard.setLocation(originalLocation);
                timer.stop();
            }
        });
        timer.start();
    }

    private void animateHintFeedback() {
        Color original = feedbackLabel.getForeground();
        feedbackLabel.setForeground(UITheme.SOFT_PURPLE.brighter());

        Timer timer = new Timer(300, e -> feedbackLabel.setForeground(original));
        timer.setRepeats(false);
        timer.start();
    }

    private String getMascotSymbol() {
        String mascot = session.getMascot();
        return "★";
    }

    private String scramble(String word) {
        if (word.length() <= 1) return word;

        char[] chars = word.toCharArray();
        for (int i = 0; i < chars.length - 1; i += 2) {
            char temp = chars[i];
            chars[i] = chars[i + 1];
            chars[i + 1] = temp;
        }
        return new String(chars);
    }

    private String hideLetters(String word) {
        if (word == null || word.isBlank()) {
            missingLettersAnswer = "";
            return "";
        }

        if (word.length() <= 2) {
            missingLettersAnswer = word.toLowerCase();
            return "_".repeat(word.length());
        }

        StringBuilder masked = new StringBuilder(word);
        StringBuilder missing = new StringBuilder();

        for (int i = 1; i < masked.length() - 1; i += 2) {
            missing.append(masked.charAt(i));
            masked.setCharAt(i, '_');
        }

        missingLettersAnswer = missing.toString().toLowerCase();
        return masked.toString();
    }
}