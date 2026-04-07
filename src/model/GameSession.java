package model;

import java.util.LinkedHashSet;
import java.util.Set;

public class GameSession {
    private String level;
    private String mode;
    private int totalQuestions;
    private int correctAnswers;
    private int starsEarned;
    private int currentStreak;
    private int bestStreak;

    private boolean soundEnabled;
    private String mascot;
    private String theme;
    private String wordSource;

    private final Set<String> badges;

    public GameSession() {
        this.level = "Beginner";
        this.mode = "Classic";
        this.totalQuestions = 0;
        this.correctAnswers = 0;
        this.starsEarned = 0;
        this.currentStreak = 0;
        this.bestStreak = 0;

        this.soundEnabled = true;
        this.mascot = "Star";
        this.theme = "Default";
        this.wordSource = "BuiltIn";

        this.badges = new LinkedHashSet<>();
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getLevel() {
        return level;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public String getMode() {
        return mode;
    }

    public void recordCorrectAnswer() {
        totalQuestions++;
        correctAnswers++;
        currentStreak++;
        if (currentStreak > bestStreak) {
            bestStreak = currentStreak;
        }
        updateBadges();
    }

    public void recordWrongAnswer() {
        totalQuestions++;
        currentStreak = 0;
        updateBadges();
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getScorePercentage() {
        if (totalQuestions == 0) {
            return 0;
        }
        return (correctAnswers * 100) / totalQuestions;
    }

    public void addStars(int stars) {
        starsEarned += stars;
        updateBadges();
    }

    public int getStarsEarned() {
        return starsEarned;
    }

    public int getCurrentStreak() {
        return currentStreak;
    }

    public int getBestStreak() {
        return bestStreak;
    }

    public void unlockBadge(String badge) {
        badges.add(badge);
    }

    public Set<String> getBadges() {
        return badges;
    }

    public boolean hasBadge(String badge) {
        return badges.contains(badge);
    }

    public void markPerfectStart() {
        badges.add("Perfect Start");
    }

    public void markLevelChampion() {
        badges.add("Level Champion");
    }

    private void updateBadges() {
        if (starsEarned >= 1) {
            badges.add("First Star");
        }
        if (correctAnswers >= 3) {
            badges.add("Word Winner");
        }
        if (bestStreak >= 3) {
            badges.add("Streak Star");
        }
    }

    public boolean isSoundEnabled() {
        return soundEnabled;
    }

    public void setSoundEnabled(boolean soundEnabled) {
        this.soundEnabled = soundEnabled;
    }

    public String getMascot() {
        return mascot;
    }

    public void setMascot(String mascot) {
        this.mascot = mascot;
    }

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }
    
    public String getWordSource() {
        return wordSource;
    }

    public void setWordSource(String wordSource) {
        this.wordSource = wordSource;
    }

    public void resetProgress() {
        totalQuestions = 0;
        correctAnswers = 0;
        starsEarned = 0;
        currentStreak = 0;
    }
}