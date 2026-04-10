import javax.swing.*;
import java.awt.*;

public class LayoutExplorer extends JFrame {

    public LayoutExplorer() {
        setTitle("Layout Explorer");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        topPanel.setBackground(Color.YELLOW); // gold equivalent
        topPanel.add(new JButton("File"));
        topPanel.add(new JButton("Save"));
        topPanel.add(new JButton("Cancel"));
        add(topPanel, BorderLayout.NORTH);

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel coursesTitle = new JLabel("Courses");
        coursesTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        leftPanel.add(coursesTitle);
        leftPanel.add(Box.createVerticalStrut(8));

        for (String course : new String[]{"CS101", "CS201", "CS221", "CS301"}) {
            JLabel label = new JLabel(course);
            label.setAlignmentX(Component.LEFT_ALIGNMENT);
            leftPanel.add(label);
            leftPanel.add(Box.createVerticalStrut(8));
        }
        add(leftPanel, BorderLayout.WEST);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0; gbc.gridy = 0;
        centerPanel.add(new JLabel("First Name"), gbc);
        gbc.gridx = 1;
        centerPanel.add(new JTextField(12), gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        centerPanel.add(new JLabel("Last Name"), gbc);
        gbc.gridx = 1;
        centerPanel.add(new JTextField(12), gbc);

        add(centerPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {
        new LayoutExplorer();
    }
}