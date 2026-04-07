package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class UITheme {

    public static final Color BACKGROUND = new Color(236, 243, 252);
    public static final Color CARD_BACKGROUND = new Color(255, 255, 255);
    public static final Color CARD = CARD_BACKGROUND;

    public static final Color PRIMARY = new Color(74, 134, 232);
    public static final Color SECONDARY = new Color(247, 167, 64);
    public static final Color SUCCESS = new Color(22, 201, 128);
    public static final Color DANGER = new Color(255, 96, 102);
    public static final Color SOFT_PURPLE = new Color(160, 118, 245);

    public static final Color TEXT_DARK = new Color(43, 58, 92);
    public static final Color TEXT_MID = new Color(98, 116, 153);
    public static final Color TEXT_LIGHT = new Color(255, 255, 255);

    public static final Color BORDER_SOFT = new Color(210, 223, 242);
    public static final Color SHADOW = new Color(42, 63, 95, 32);

    public static final Font TITLE_FONT = new Font("Arial Rounded MT Bold", Font.BOLD, 38);
    public static final Font SUBTITLE_FONT = new Font("Arial Rounded MT Bold", Font.BOLD, 20);
    public static final Font BODY_FONT = new Font("Arial Rounded MT Bold", Font.PLAIN, 16);
    public static final Font BUTTON_FONT = new Font("Arial Rounded MT Bold", Font.BOLD, 18);
    public static final Font SECTION_FONT = new Font("Arial Rounded MT Bold", Font.BOLD, 24);
    public static final Font HERO_FONT = new Font("Arial Rounded MT Bold", Font.BOLD, 56);

    private UITheme() {
    }

    public static JLabel createTitleLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(TITLE_FONT);
        label.setForeground(TEXT_DARK);
        return label;
    }

    public static JLabel createHeroLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(HERO_FONT);
        label.setForeground(TEXT_DARK);
        return label;
    }

    public static JLabel createSubtitleLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(SUBTITLE_FONT);
        label.setForeground(TEXT_MID);
        return label;
    }

    public static JLabel createSectionLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(SECTION_FONT);
        label.setForeground(TEXT_DARK);
        return label;
    }

    public static JLabel createInfoLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(BODY_FONT);
        label.setForeground(TEXT_MID);
        return label;
    }

    public static JPanel createCardPanel() {
        return new RoundedCardPanel();
    }

    public static JPanel createScreenBackgroundPanel() {
        return new DecorativeBackgroundPanel();
    }

    public static JButton createStyledButton(String text, Color baseColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                Color fill = baseColor;
                if (!isEnabled()) {
                    fill = new Color(190, 198, 214);
                } else if (getModel().isPressed()) {
                    fill = darken(baseColor, 0.12f);
                } else if (getModel().isRollover()) {
                    fill = brighten(baseColor, 0.08f);
                }

                g2.setColor(new Color(0, 0, 0, 22));
                g2.fillRoundRect(3, 5, getWidth() - 6, getHeight() - 4, 24, 24);

                GradientPaint gradient = new GradientPaint(
                        0, 0, brighten(fill, 0.05f),
                        0, getHeight(), darken(fill, 0.06f)
                );
                g2.setPaint(gradient);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 6, 24, 24);

                g2.setColor(new Color(255, 255, 255, 70));
                g2.drawRoundRect(0, 0, getWidth() - 2, getHeight() - 7, 24, 24);

                g2.dispose();
                super.paintComponent(g);
            }
        };

        button.setFont(BUTTON_FONT);
        button.setForeground(TEXT_LIGHT);
        button.setFocusPainted(false);
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(230, 58));
        button.setBorder(new EmptyBorder(12, 20, 12, 20));
        button.setHorizontalTextPosition(SwingConstants.CENTER);
        button.setVerticalTextPosition(SwingConstants.CENTER);

        return button;
    }

    public static JTextField styleInputField(JTextField field) {
        field.setFont(new Font("Dialog", Font.BOLD, 18));
        field.setForeground(TEXT_DARK);
        field.setBackground(Color.WHITE);
        field.setCaretColor(PRIMARY);

        field.setBorder(BorderFactory.createLineBorder(new Color(162, 190, 232), 3, true));
        field.setMargin(new Insets(8, 14, 8, 14));

        field.setPreferredSize(new Dimension(300, 54));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 54));
        field.setMinimumSize(new Dimension(200, 54));

        return field;
    }

    public static JPanel createBubblePanel(Color bg, int arc, Insets padding) {
        JPanel panel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(padding));
        return panel;
    }

    public static Color brighten(Color color, float amount) {
        int r = color.getRed();
        int g = color.getGreen();
        int b = color.getBlue();

        r += Math.round((255 - r) * amount);
        g += Math.round((255 - g) * amount);
        b += Math.round((255 - b) * amount);

        return new Color(
                Math.min(255, r),
                Math.min(255, g),
                Math.min(255, b),
                color.getAlpha()
        );
    }

    public static Color darken(Color color, float amount) {
        int r = Math.round(color.getRed() * (1 - amount));
        int g = Math.round(color.getGreen() * (1 - amount));
        int b = Math.round(color.getBlue() * (1 - amount));

        return new Color(
                Math.max(0, r),
                Math.max(0, g),
                Math.max(0, b),
                color.getAlpha()
        );
    }

    private static class RoundedCardPanel extends JPanel {
        RoundedCardPanel() {
            setOpaque(false);
            setBackground(CARD_BACKGROUND);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(SHADOW);
            g2.fillRoundRect(8, 10, getWidth() - 16, getHeight() - 10, 34, 34);

            GradientPaint gradient = new GradientPaint(
                    0, 0, brighten(getBackground(), 0.03f),
                    0, getHeight(), darken(getBackground(), 0.02f)
            );
            g2.setPaint(gradient);
            g2.fillRoundRect(0, 0, getWidth() - 8, getHeight() - 12, 34, 34);

            g2.setColor(BORDER_SOFT);
            g2.drawRoundRect(0, 0, getWidth() - 9, getHeight() - 13, 34, 34);

            g2.dispose();
            super.paintComponent(g);
        }
    }

    private static class DecorativeBackgroundPanel extends JPanel {
        DecorativeBackgroundPanel() {
            setOpaque(true);
            setBackground(BACKGROUND);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(242, 247, 255),
                    getWidth(), getHeight(), new Color(229, 238, 250)
            );
            g2.setPaint(gradient);
            g2.fillRect(0, 0, getWidth(), getHeight());

            g2.setColor(new Color(255, 255, 255, 170));
            g2.fillOval(-80, -50, 260, 260);
            g2.fillOval(getWidth() - 220, 20, 280, 280);
            g2.fillOval(40, getHeight() - 240, 360, 360);

            g2.setColor(new Color(160, 118, 245, 55));
            g2.fillOval(120, 320, 90, 90);
            g2.fillOval(getWidth() - 440, getHeight() - 250, 360, 360);
            g2.fillOval(160, 260, 60, 60);

            g2.setColor(new Color(74, 134, 232, 50));
            g2.fillOval(getWidth() - 470, 260, 240, 240);
            g2.fillOval(230, 120, 100, 100);

            g2.setColor(new Color(22, 201, 128, 45));
            g2.fillOval(410, getHeight() - 200, 95, 95);

            g2.setColor(new Color(255, 255, 255, 100));
            for (int i = 0; i < 12; i++) {
                int size = 22 + (i * 5);
                int x = (i * 97) % Math.max(1, getWidth());
                int y = (i * 143) % Math.max(1, getHeight());
                g2.fillOval(x, y, size, size);
            }

            g2.dispose();
        }
    }
}
