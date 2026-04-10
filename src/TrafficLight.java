import javax.swing.*;
import java.awt.*;

public class TrafficLight extends JFrame {

    public TrafficLight() {
        setTitle("Traffic Light");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.DARK_GRAY);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(createCircle(Color.RED, 1.0f));       // active
        panel.add(Box.createVerticalStrut(5));
        panel.add(createCircle(Color.YELLOW, 0.3f));    // dim
        panel.add(Box.createVerticalStrut(5));
        panel.add(createCircle(Color.GREEN, 0.3f));     // dim
        panel.add(Box.createVerticalStrut(5));

        JLabel stopLabel = new JLabel("Stop");
        stopLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        stopLabel.setForeground(Color.WHITE);
        stopLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(stopLabel);

        add(panel);
        pack();
        setVisible(true);
    }

    private JPanel createCircle(Color color, float opacity) {
        JPanel circle = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, opacity));

                g2.setColor(color);
                g2.fillOval(1, 1, 58, 58);

                g2.setColor(Color.DARK_GRAY);
                g2.setStroke(new BasicStroke(2));
                g2.drawOval(1, 1, 58, 58);
            }
        };
        circle.setPreferredSize(new Dimension(60, 60));
        circle.setMaximumSize(new Dimension(60, 60));
        circle.setBackground(Color.DARK_GRAY);
        circle.setAlignmentX(Component.CENTER_ALIGNMENT);
        return circle;
    }

    public static void main(String[] args) {
        new TrafficLight();
    }
}