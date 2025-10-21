import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class test {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Student Grade Management System");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        // Main panel with GridBagLayout
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(230, 230, 250)); // Light lavender background
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8); // Padding

        JLabel title = new JLabel("Student Grade Management System");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(new Color(60, 60, 120));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(title, gbc);
        gbc.gridwidth = 1;

        // Row 1: Student Name
        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(new JLabel("Student Name: "), gbc);
        gbc.gridx = 1;
        JTextField name = new JTextField(20);
        panel.add(name, gbc);

        // Row 2: Quiz Marks
        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(new JLabel("Quiz Marks: "), gbc);
        gbc.gridx = 1;
        JTextField quizmark = new JTextField(20);
        panel.add(quizmark, gbc);

        // Row 3: Mid Marks
        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(new JLabel("Mid Marks: "), gbc);
        gbc.gridx = 1;
        JTextField midmark = new JTextField(20);
        panel.add(midmark, gbc);

        // Row 4: Final Marks
        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(new JLabel("Final Marks: "), gbc);
        gbc.gridx = 1;
        JTextField finalmark = new JTextField(20);
        panel.add(finalmark, gbc);

        // Row 5: Average
        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(new JLabel("Average: "), gbc);
        gbc.gridx = 1;
        JTextField average = new JTextField(20);
        average.setEditable(false);
        average.setBackground(Color.WHITE);
        panel.add(average, gbc);

        // Row 6: Buttons (on one row)
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        JButton calgrade = new JButton("Calculate Grade");
        JButton showresult = new JButton("Show Result");
        JButton reset = new JButton("Reset");

        // Make buttons look nice
        Color btnColor = new Color(100, 149, 237);
        for (JButton btn : new JButton[]{calgrade, showresult, reset}) {
            btn.setBackground(btnColor);
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
            btn.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        }

        buttonPanel.add(calgrade);
        buttonPanel.add(showresult);
        buttonPanel.add(reset);
        panel.add(buttonPanel, gbc);

        // Button Actions
        calgrade.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double a = Double.parseDouble(quizmark.getText());
                    double b = Double.parseDouble(midmark.getText());
                    double c = Double.parseDouble(finalmark.getText());
                    double avg = (a * 0.2) + (b * 0.3) + (c * 0.5);
                    average.setText(String.format("%.2f", avg));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter valid numbers!");
                }
            }
        });

        showresult.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double a = Double.parseDouble(quizmark.getText());
                    double b = Double.parseDouble(midmark.getText());
                    double c = Double.parseDouble(finalmark.getText());
                    double avg = (a * 0.2) + (b * 0.3) + (c * 0.5);
                    average.setText(String.format("%.2f", avg));
                    JOptionPane.showMessageDialog(frame,
                            "Student Name: " + name.getText() +
                                    "\nAverage Marks: " + String.format("%.2f", avg),
                            "Result", JOptionPane.INFORMATION_MESSAGE);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter valid numbers!");
                }
            }
        });

        reset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                name.setText("");
                quizmark.setText("");
                midmark.setText("");
                finalmark.setText("");
                average.setText("");
            }
        });

        frame.add(panel);
        frame.setVisible(true);
    }
}
