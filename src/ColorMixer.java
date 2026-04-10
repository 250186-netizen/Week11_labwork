import javax.swing.*;
import java.awt.*;

public class ColorMixer extends JFrame {

    // 1. Change these values (0.0 to 1.0) to get different colors!
    static double r = 0.23;
    static double g = 0.65;
    static double b = 0.80;

    public ColorMixer() {
        setTitle("Color Mixer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // VBox equivalent - centered, spacing 8, padding 20
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 2. Rectangle 200x200 filled with the color
        JPanel colorBox = new JPanel() {
            @Override
            protected void paintComponent(Graphics g2) {
                super.paintComponent(g2);
                g2.setColor(new Color((float) r, (float) g, (float) b, 1.0f));
                g2.fillRect(0, 0, 200, 200);
            }
        };
        colorBox.setPreferredSize(new Dimension(200, 200));
        colorBox.setMaximumSize(new Dimension(200, 200));
        colorBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(colorBox);
        panel.add(Box.createVerticalStrut(8));

        // 3. R, G, B labels
        String[] rgbLabels = {
                String.format("R: %.2f", r),
                String.format("G: %.2f", g),
                String.format("B: %.2f", b)
        };
        for (String text : rgbLabels) {
            JLabel label = new JLabel(text);
            label.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(label);
            panel.add(Box.createVerticalStrut(8));
        }

        // 4. Hex code in bold
        String hex = String.format("#%02X%02X%02X",
                (int)(r * 255), (int)(g * 255), (int)(b * 255));
        JLabel hexLabel = new JLabel(hex);
        hexLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        hexLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(hexLabel);

        add(panel);
        pack();
        setVisible(true);
    }

    public static void main(String[] args) {
        // Run with combination 1
        r = 0.23; g = 0.65; b = 0.80;
        new ColorMixer();

        // Run with combination 2
        r = 0.85; g = 0.20; b = 0.40;
        new ColorMixer();

        // Run with combination 3
        r = 0.10; g = 0.75; b = 0.30;
        new ColorMixer();
    }
}