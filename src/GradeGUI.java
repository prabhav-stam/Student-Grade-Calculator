import javax.swing.*;
import java.awt.*;

public class GradeGUI {
    JFrame frame;
    JTextField nameField, rollField;
    JTextField[] marksFields = new JTextField[5];
    JTextArea resultArea;

    public GradeGUI() {
        frame = new JFrame("Student Grade Calculator");
        frame.setSize(500, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        frame.add(panel);

        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int y = 0;

        panel.add(new JLabel("Name:"), setPos(gbc, 0, y));
        nameField = new JTextField(15);
        panel.add(nameField, setPos(gbc, 1, y++));

        panel.add(new JLabel("Roll No:"), setPos(gbc, 0, y));
        rollField = new JTextField(15);
        panel.add(rollField, setPos(gbc, 1, y++));

        for (int i = 0; i < 5; i++) {
            panel.add(new JLabel("Subject " + (i + 1) + " Marks:"), setPos(gbc, 0, y));
            marksFields[i] = new JTextField(15);
            panel.add(marksFields[i], setPos(gbc, 1, y++));
        }

        JButton calcButton = new JButton("Calculate Grade");
        gbc.gridwidth = 2;
        panel.add(calcButton, setPos(gbc, 0, y++));
        gbc.gridwidth = 1;

        JButton resetButton = new JButton("Reset");
        panel.add(resetButton, setPos(gbc, 0, y++, 2));

        resultArea = new JTextArea(6, 30);
        resultArea.setEditable(false);
        panel.add(resultArea, setPos(gbc, 0, y++, 2));

        calcButton.addActionListener(e -> {
            try {
                String name = nameField.getText();
                String roll = rollField.getText();
                int[] marks = new int[5];

                for (int i = 0; i < 5; i++) {
                    marks[i] = Integer.parseInt(marksFields[i].getText());
                }

                Student s = new Student(name, roll, marks);
                String report = GradeCalculator.generateReport(s);
                resultArea.setText(report);
                GradeCalculator.saveToFile(s);
            } catch (Exception ex) {
                resultArea.setText("Please enter valid numbers!");
            }
        });

        resetButton.addActionListener(e -> {
            nameField.setText("");
            rollField.setText("");
            for (JTextField markField : marksFields) {
                markField.setText("");
            }
            resultArea.setText("");
        });

        frame.setVisible(true);
    }

    private GridBagConstraints setPos(GridBagConstraints gbc, int x, int y) {
        gbc.gridx = x;
        gbc.gridy = y;
        return gbc;
    }

    private GridBagConstraints setPos(GridBagConstraints gbc, int x, int y, int width) {
        gbc.gridx = x;
        gbc.gridy = y;
        gbc.gridwidth = width;
        return gbc;
    }
}