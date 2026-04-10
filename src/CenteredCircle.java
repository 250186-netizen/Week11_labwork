import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class CenteredCircle extends JFrame {

    public CenteredCircle() {
        setTitle("Centered Circle");
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        CirclePanel panel = new CirclePanel();
        add(panel);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                panel.repaint(); // circle always stays centered
            }
        });

        setVisible(true);
    }

    static class CirclePanel extends JPanel {
        private final int RADIUS = 50;

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int centerX = getWidth() / 2;
            int centerY = getHeight() / 2;

            g2.setColor(Color.WHITE);
            g2.fillOval(centerX - RADIUS, centerY - RADIUS, RADIUS * 2, RADIUS * 2);

            g2.setColor(Color.BLACK);
            g2.setStroke(new BasicStroke(2));
            g2.drawOval(centerX - RADIUS, centerY - RADIUS, RADIUS * 2, RADIUS * 2);
        }
    }

    public static void main(String[] args) {
        new CenteredCircle();
    }
}