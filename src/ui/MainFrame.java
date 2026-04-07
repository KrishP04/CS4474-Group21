package ui;

import model.GameSession;
import model.WordRepository;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    public static final String SPLASH = "Splash";
    public static final String MAIN_MENU = "MainMenu";
    public static final String TUTORIAL = "Tutorial";
    public static final String LEVEL_SELECT = "LevelSelect";
    public static final String MODE_SELECT = "ModeSelect";
    public static final String GAME = "Game";
    public static final String PROGRESS = "Progress";
    public static final String LEVEL_COMPLETE = "LevelComplete";
    public static final String REWARDS = "Rewards";
    public static final String SETTINGS = "Settings";
    public static final String HELP = "Help";
    public static final String SESSION_SUMMARY = "SessionSummary";
    public static final String WORD_SOURCE_SELECT = "WordSourceSelect";
    public static final String CUSTOM_WORDS = "CustomWords";

    private final CardLayout cardLayout;
    private final JPanel cardPanel;

    private final GameSession session;
    private final WordRepository repository;

    private final SplashPanel splashPanel;
    private final MainMenuPanel mainMenuPanel;
    private final TutorialPanel tutorialPanel;
    private final LevelSelectPanel levelSelectPanel;
    private final ModeSelectPanel modeSelectPanel;
    private final GamePanel gamePanel;
    private final ProgressPanel progressPanel;
    private final LevelCompletePanel levelCompletePanel;
    private final RewardsPanel rewardsPanel;
    private final SettingsPanel settingsPanel;
    private final HelpPanel helpPanel;
    private final SessionSummaryPanel sessionSummaryPanel;
    private final WordSourceSelectPanel wordSourceSelectPanel;
    private final CustomWordsPanel customWordPanel;

    public MainFrame() {
        setTitle("Spelling Adventure");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        session = new GameSession();
        repository = new WordRepository();

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        splashPanel = new SplashPanel(this);
        mainMenuPanel = new MainMenuPanel(this);
        tutorialPanel = new TutorialPanel(this);
        levelSelectPanel = new LevelSelectPanel(this);
        modeSelectPanel = new ModeSelectPanel(this);
        gamePanel = new GamePanel(this, session, repository);
        progressPanel = new ProgressPanel(this, session);
        levelCompletePanel = new LevelCompletePanel(this, session);
        rewardsPanel = new RewardsPanel(this, session);
        settingsPanel = new SettingsPanel(this, session);
        helpPanel = new HelpPanel(this);
        sessionSummaryPanel = new SessionSummaryPanel(this, session);
        wordSourceSelectPanel = new WordSourceSelectPanel(this);
        customWordPanel = new CustomWordsPanel(this, repository);

        cardPanel.add(splashPanel, SPLASH);
        cardPanel.add(mainMenuPanel, MAIN_MENU);
        cardPanel.add(tutorialPanel, TUTORIAL);
        cardPanel.add(levelSelectPanel, LEVEL_SELECT);
        cardPanel.add(modeSelectPanel, MODE_SELECT);
        cardPanel.add(gamePanel, GAME);
        cardPanel.add(progressPanel, PROGRESS);
        cardPanel.add(levelCompletePanel, LEVEL_COMPLETE);
        cardPanel.add(rewardsPanel, REWARDS);
        cardPanel.add(settingsPanel, SETTINGS);
        cardPanel.add(helpPanel, HELP);
        cardPanel.add(sessionSummaryPanel, SESSION_SUMMARY);
        cardPanel.add(wordSourceSelectPanel, WORD_SOURCE_SELECT);
        cardPanel.add(customWordPanel, CUSTOM_WORDS);

        add(cardPanel);
        showScreen(SPLASH);
    }

    public void showScreen(String screenName) {
        if (PROGRESS.equals(screenName)) {
            progressPanel.refresh();
        }
        if (LEVEL_COMPLETE.equals(screenName)) {
            levelCompletePanel.refresh();
        }
        if (REWARDS.equals(screenName)) {
            rewardsPanel.refresh();
        }
        if (SESSION_SUMMARY.equals(screenName)) {
            sessionSummaryPanel.refresh();
        }
        cardLayout.show(cardPanel, screenName);
    }

    public void selectLevel(String level) {
        session.setLevel(level);
        showScreen(MODE_SELECT);
    }

    public void startGameForMode(String mode) {
        session.setMode(mode);
        session.resetProgress();
        gamePanel.loadLevelAndMode(session.getLevel(), mode);
        showScreen(GAME);
    }

    public void showLevelCompleteScreen() {
        showScreen(LEVEL_COMPLETE);
    }
    
    public void selectWordSource(String source) {
        session.setWordSource(source);
        showScreen(LEVEL_SELECT);
    }
}