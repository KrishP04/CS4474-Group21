package ui;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ConfettiOverlay extends JPanel {
    private static class ConfettiPiece {
        double x;
        double y;
        double size;
        double speedY;
        double driftX;
        double rotation;
        double rotationSpeed;
        Color color;
        int shape; // 0 = rect, 1 = oval
    }

    private final List<ConfettiPiece> pieces = new ArrayList<>();
    private final Random random = new Random();
    private Timer timer;
    private long startTime;

    public ConfettiOverlay() {
        setOpaque(false);
        setVisible(false);
    }

    public void burst() {
        pieces.clear();

        int width = Math.max(getWidth(), 900);
        int pieceCount = 90;

        for (int i = 0; i < pieceCount; i++) {
            ConfettiPiece p = new ConfettiPiece();
            p.x = random.nextInt(width);
            p.y = -random.nextInt(250);
            p.size = 8 + random.nextInt(10);
            p.speedY = 2.5 + random.nextDouble() * 3.5;
            p.driftX = -1.5 + random.nextDouble() * 3.0;
            p.rotation = random.nextDouble() * 360;
            p.rotationSpeed = -8 + random.nextDouble() * 16;
            p.color = randomConfettiColor();
            p.shape = random.nextInt(2);
            pieces.add(p);
        }

        startTime = System.currentTimeMillis();
        setVisible(true);

        if (timer != null && timer.isRunning()) {
            timer.stop();
        }

        timer = new Timer(16, e -> updateAnimation());
        timer.start();
    }

    private void updateAnimation() {
        int height = getHeight();

        for (ConfettiPiece p : pieces) {
            p.x += p.driftX;
            p.y += p.speedY;
            p.rotation += p.rotationSpeed;
        }

        repaint();

        boolean allOffScreen = true;
        for (ConfettiPiece p : pieces) {
            if (p.y < height + 30) {
                allOffScreen = false;
                break;
            }
        }

        boolean tooLong = System.currentTimeMillis() - startTime > 2200;

        if (allOffScreen || tooLong) {
            timer.stop();
            pieces.clear();
            setVisible(false);
            repaint();
        }
    }

    private Color randomConfettiColor() {
        Color[] colors = {
                new Color(255, 99, 132),
                new Color(255, 206, 86),
                new Color(75, 192, 192),
                new Color(54, 162, 235),
                new Color(153, 102, 255),
                new Color(76, 175, 80),
                new Color(255, 152, 0),
                new Color(244, 67, 54)
        };
        return colors[random.nextInt(colors.length)];
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        for (ConfettiPiece p : pieces) {
            Graphics2D pieceGraphics = (Graphics2D) g2.create();

            pieceGraphics.translate(p.x, p.y);
            pieceGraphics.rotate(Math.toRadians(p.rotation));
            pieceGraphics.setColor(p.color);

            int s = (int) p.size;

            if (p.shape == 0) {
                pieceGraphics.fillRoundRect(-s / 2, -s / 2, s, s / 2 + 4, 4, 4);
            } else {
                pieceGraphics.fillOval(-s / 2, -s / 2, s, s);
            }

            pieceGraphics.dispose();
        }

        g2.dispose();
    }
}
