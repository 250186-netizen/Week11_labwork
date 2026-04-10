import javax.swing.*;
import java.awt.*;

public class ShapesPanel extends JFrame {

    public ShapesPanel() {
        setTitle("Shapes");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));

        panel.add(new RoundedRect());   // 1. Red rectangle
        panel.add(new BlueCircle());    // 2. Blue circle
        panel.add(new GreenEllipse());  // 3. Green ellipse

        add(panel);
        setVisible(true);
    }

    static class RoundedRect extends JPanel {
        RoundedRect() { setPreferredSize(new Dimension(80, 60)); setOpaque(false); }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Color.RED);
            g2.fillRoundRect(1, 1, 78, 58, 20, 20);
            g2.setColor(Color.BLACK);
            g2.setStroke(new BasicStroke(2));
            g2.drawRoundRect(1, 1, 78, 58, 20, 20);
        }
    }

    static class BlueCircle extends JPanel {
        BlueCircle() { setPreferredSize(new Dimension(80, 80)); setOpaque(false); }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Color.BLUE);
            g2.fillOval(1, 1, 78, 78);
            g2.setColor(Color.BLACK);
            g2.setStroke(new BasicStroke(2));
            g2.drawOval(1, 1, 78, 78);
        }
    }

    static class GreenEllipse extends JPanel {
        GreenEllipse() { setPreferredSize(new Dimension(100, 60)); setOpaque(false); }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Color.GREEN);
            g2.fillOval(1, 1, 98, 58);
            g2.setColor(Color.BLACK);
            g2.setStroke(new BasicStroke(2));
            g2.drawOval(1, 1, 98, 58);
        }
    }

    public static void main(String[] args) {
        new ShapesPanel();
    }
}