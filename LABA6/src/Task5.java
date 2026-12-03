import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;

public class Task5 extends JFrame {

    public Task5() {
        setTitle("Пружний відскок кола у фреймі");
        setSize(600, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        add(new BouncePanel());
    }

    private static class BouncePanel extends JPanel {
        private final double baseRadius = 32.0;
        private double x = 120.0;
        private double y = 100.0;
        private double vx = 4.2;
        private double vy = 3.4;

        private double scaleX = 1.0;
        private double scaleY = 1.0;
        private int squashFrames = 0;

        public BouncePanel() {
            setBackground(new Color(245, 247, 250));
            Timer timer = new Timer(16, e -> {
                updatePhysics();
                repaint();
            });
            timer.start();
        }

        private void updatePhysics() {
            int panelWidth = Math.max(getWidth(), 1);
            int panelHeight = Math.max(getHeight(), 1);

            x += vx;
            y += vy;

            if (squashFrames > 0) {
                squashFrames--;
                scaleX += (1.0 - scaleX) * 0.25;
                scaleY += (1.0 - scaleY) * 0.25;
            } else {
                scaleX = 1.0;
                scaleY = 1.0;
            }

            if (x - baseRadius <= 0) {
                x = baseRadius;
                vx = Math.abs(vx);
                triggerElasticSquash(true);
            } else if (x + baseRadius >= panelWidth) {
                x = panelWidth - baseRadius;
                vx = -Math.abs(vx);
                triggerElasticSquash(true);
            }

            if (y - baseRadius <= 0) {
                y = baseRadius;
                vy = Math.abs(vy);
                triggerElasticSquash(false);
            } else if (y + baseRadius >= panelHeight) {
                y = panelHeight - baseRadius;
                vy = -Math.abs(vy);
                triggerElasticSquash(false);
            }
        }

        private void triggerElasticSquash(boolean horizontalHit) {
            squashFrames = 7;
            if (horizontalHit) {
                scaleX = 0.78;
                scaleY = 1.22;
            } else {
                scaleX = 1.22;
                scaleY = 0.78;
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            double drawW = baseRadius * 2 * scaleX;
            double drawH = baseRadius * 2 * scaleY;
            double drawX = x - drawW / 2.0;
            double drawY = y - drawH / 2.0;

            g2.setColor(new Color(30, 115, 210));
            g2.fill(new Ellipse2D.Double(drawX, drawY, drawW, drawH));

            g2.setColor(new Color(15, 65, 130));
            g2.setStroke(new BasicStroke(2.5f));
            g2.draw(new Ellipse2D.Double(drawX, drawY, drawW, drawH));

            g2.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Task5().setVisible(true));
    }
}