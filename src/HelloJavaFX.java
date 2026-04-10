import javax.swing.*;
import java.awt.*;

public class HelloJavaFX extends JFrame {

    public HelloJavaFX() {
        setTitle("Student Card");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel nameLabel = new JLabel("Sharipov Mirmaqsud");
        nameLabel.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 20));
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel idLabel = new JLabel("ID: 250186");
        idLabel.setForeground(Color.RED);
        idLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(Box.createVerticalGlue());
        panel.add(nameLabel);
        panel.add(Box.createVerticalStrut(10)); // spacing 10
        panel.add(idLabel);
        panel.add(Box.createVerticalGlue());

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        new HelloJavaFX();
    }
}