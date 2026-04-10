import javax.swing.*;
import java.awt.*;

public class ProfileCard extends JFrame {

    public ProfileCard() {
        setTitle("Profile Card");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 12));
        topPanel.setBackground(new Color(0x2C, 0x3E, 0x50)); // #2C3E50
        JLabel nameLabel = new JLabel("Sharipov Mirmaqsud");
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        nameLabel.setForeground(Color.WHITE);
        topPanel.add(nameLabel);
        add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        centerPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        String[][] data = {
                {"Department:", "Computer Science"},
                {"Year:",       "1st Year"},
                {"GPA:",        "3.33"}
        };

        for (int row = 0; row < data.length; row++) {
            gbc.gridx = 0; gbc.gridy = row;
            JLabel key = new JLabel(data[row][0]);
            key.setFont(new Font("SansSerif", Font.BOLD, 13));
            centerPanel.add(key, gbc);

            gbc.gridx = 1;
            centerPanel.add(new JLabel(data[row][1]), gbc);
        }
        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 8));
        bottomPanel.setBackground(new Color(0xEC, 0xF0, 0xF1)); // #ECF0F1
        JLabel uniLabel = new JLabel("New Uzbekistan University");
        uniLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        bottomPanel.add(uniLabel);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    public static void main(String[] args) {
        new ProfileCard();
    }
}