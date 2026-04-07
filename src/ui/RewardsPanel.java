package ui;

import model.GameSession;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Set;

public class RewardsPanel extends JPanel {
    private final GameSession session;
    private final JLabel starLabel;
    private final JPanel badgeContainer;

    public RewardsPanel(MainFrame frame, GameSession session) {
        this.session = session;

        setLayout(new BorderLayout(18, 18));
        setBackground(UITheme.BACKGROUND);
        setBorder(new EmptyBorder(22, 22, 22, 22));

        JLabel title = UITheme.createTitleLabel("Rewards and Badges");
        JLabel subtitle = UITheme.createInfoLabel("Track your stars and unlocked achievements");
        subtitle.setBorder(new EmptyBorder(0, 0, 6, 0));

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        header.add(title);
        header.add(Box.createVerticalStrut(4));
        header.add(subtitle);

        JPanel content = new JPanel(new GridLayout(1, 2, 16, 16));
        content.setOpaque(false);

        JPanel leftCard = UITheme.createCardPanel();
        leftCard.setLayout(new BoxLayout(leftCard, BoxLayout.Y_AXIS));
        leftCard.setBorder(new EmptyBorder(24, 24, 24, 24));

        JLabel starsTitle = UITheme.createSectionLabel("Star Summary");
        starsTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel starsBubble = UITheme.createBubblePanel(
                new Color(255, 247, 235), 24, new Insets(20, 20, 20, 20)
        );
        starsBubble.setLayout(new BoxLayout(starsBubble, BoxLayout.Y_AXIS));
        starsBubble.setMaximumSize(new Dimension(Integer.MAX_VALUE, 180));
        starsBubble.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel starIcon = new JLabel("★", SwingConstants.CENTER);
        starIcon.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 56));
        starIcon.setForeground(UITheme.SECONDARY);
        starIcon.setAlignmentX(Component.CENTER_ALIGNMENT);

        starLabel = new JLabel("", SwingConstants.CENTER);
        starLabel.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 22));
        starLabel.setForeground(UITheme.TEXT_DARK);
        starLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel starText = new JLabel(
                "<html><div style='text-align:center; line-height:1.5;'>Earn more stars by answering correctly, using fewer hints, and building streaks.</div></html>",
                SwingConstants.CENTER
        );
        starText.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 14));
        starText.setForeground(UITheme.TEXT_MID);
        starText.setAlignmentX(Component.CENTER_ALIGNMENT);

        starsBubble.add(starIcon);
        starsBubble.add(Box.createVerticalStrut(8));
        starsBubble.add(starLabel);
        starsBubble.add(Box.createVerticalStrut(10));
        starsBubble.add(starText);

        JPanel guideCard = UITheme.createBubblePanel(
                new Color(244, 250, 247), 22, new Insets(16, 16, 16, 16)
        );
        guideCard.setLayout(new BoxLayout(guideCard, BoxLayout.Y_AXIS));
        guideCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel guideTitle = new JLabel("Badge Guide");
        guideTitle.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 17));
        guideTitle.setForeground(UITheme.TEXT_DARK);
        guideTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        guideCard.add(guideTitle);
        guideCard.add(Box.createVerticalStrut(8));
        guideCard.add(createGuideLine("First Star", "Earn at least 1 star"));
        guideCard.add(createGuideLine("Perfect Start", "Get a word correct on the first try"));
        guideCard.add(createGuideLine("Word Winner", "Solve 3 correct answers"));
        guideCard.add(createGuideLine("Level Champion", "Finish a level"));
        guideCard.add(createGuideLine("Streak Star", "Reach a streak of 3 correct answers"));

        leftCard.add(starsTitle);
        leftCard.add(Box.createVerticalStrut(12));
        leftCard.add(starsBubble);
        leftCard.add(Box.createVerticalStrut(14));
        leftCard.add(guideCard);
        leftCard.add(Box.createVerticalGlue());

        JPanel rightCard = UITheme.createCardPanel();
        rightCard.setLayout(new BorderLayout(14, 14));
        rightCard.setBorder(new EmptyBorder(24, 24, 24, 24));

        JLabel unlockedTitle = UITheme.createSectionLabel("Unlocked Badges");

        badgeContainer = new JPanel();
        badgeContainer.setOpaque(false);
        badgeContainer.setLayout(new BoxLayout(badgeContainer, BoxLayout.Y_AXIS));

        JScrollPane scrollPane = new JScrollPane(badgeContainer);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);

        rightCard.add(unlockedTitle, BorderLayout.NORTH);
        rightCard.add(scrollPane, BorderLayout.CENTER);

        content.add(leftCard);
        content.add(rightCard);

        JButton backButton = UITheme.createStyledButton("Back to Menu", UITheme.PRIMARY);
        backButton.addActionListener(e -> frame.showScreen(MainFrame.MAIN_MENU));

        JPanel bottom = new JPanel();
        bottom.setOpaque(false);
        bottom.add(backButton);

        add(header, BorderLayout.NORTH);
        add(content, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        refresh();
    }

    public void refresh() {
        starLabel.setText("Total Stars Earned This Run: " + session.getStarsEarned());

        badgeContainer.removeAll();

        Set<String> badges = session.getBadges();

        if (badges.isEmpty()) {
            JPanel emptyCard = UITheme.createBubblePanel(
                    new Color(247, 250, 255), 22, new Insets(22, 18, 22, 18)
            );
            emptyCard.setLayout(new BoxLayout(emptyCard, BoxLayout.Y_AXIS));

            JLabel emptyIcon = new JLabel("🏅", SwingConstants.CENTER);
            emptyIcon.setFont(new Font("Dialog", Font.PLAIN, 42));
            emptyIcon.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel emptyTitle = new JLabel("No badges unlocked yet", SwingConstants.CENTER);
            emptyTitle.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 20));
            emptyTitle.setForeground(UITheme.TEXT_DARK);
            emptyTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel emptyText = new JLabel(
                    "<html><div style='text-align:center;'>Play the game, earn stars, and complete levels to unlock rewards.</div></html>",
                    SwingConstants.CENTER
            );
            emptyText.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 14));
            emptyText.setForeground(UITheme.TEXT_MID);
            emptyText.setAlignmentX(Component.CENTER_ALIGNMENT);

            emptyCard.add(emptyIcon);
            emptyCard.add(Box.createVerticalStrut(8));
            emptyCard.add(emptyTitle);
            emptyCard.add(Box.createVerticalStrut(8));
            emptyCard.add(emptyText);

            badgeContainer.add(emptyCard);
        } else {
            for (String badge : badges) {
                badgeContainer.add(createBadgeCard(badge));
                badgeContainer.add(Box.createVerticalStrut(12));
            }
        }

        badgeContainer.revalidate();
        badgeContainer.repaint();
    }

    private JPanel createBadgeCard(String badge) {
        JPanel card = UITheme.createBubblePanel(
                new Color(247, 250, 255), 22, new Insets(16, 16, 16, 16)
        );
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

        JLabel icon = new JLabel("★");
        icon.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 24));
        icon.setForeground(UITheme.SECONDARY);
        icon.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel title = new JLabel(badge);
        title.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 18));
        title.setForeground(UITheme.TEXT_DARK);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel desc = new JLabel("<html><div>Achievement unlocked during gameplay.</div></html>");
        desc.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 13));
        desc.setForeground(UITheme.TEXT_MID);
        desc.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(icon);
        card.add(Box.createVerticalStrut(4));
        card.add(title);
        card.add(Box.createVerticalStrut(4));
        card.add(desc);

        return card;
    }

    private JPanel createGuideLine(String title, String desc) {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setOpaque(false);

        JLabel left = new JLabel("• " + title);
        left.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 14));
        left.setForeground(UITheme.TEXT_DARK);

        JLabel right = new JLabel(desc);
        right.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 13));
        right.setForeground(UITheme.TEXT_MID);

        panel.add(left, BorderLayout.WEST);
        panel.add(right, BorderLayout.CENTER);
        return panel;
    }
}
