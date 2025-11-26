import javax.swing.*;

public class LoginGUI {
    public LoginGUI() {
        JFrame frame = new JFrame("Login");
        frame.setSize(300, 200);
        frame.setLayout(null);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(30, 30, 80, 25);
        frame.add(userLabel);

        JTextField userField = new JTextField();
        userField.setBounds(120, 30, 130, 25);
        frame.add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(30, 70, 80, 25);
        frame.add(passLabel);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(120, 70, 130, 25);
        frame.add(passField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(100, 110, 80, 25);
        frame.add(loginBtn);

        JLabel msgLabel = new JLabel();
        msgLabel.setBounds(30, 140, 200, 25);
        frame.add(msgLabel);

        loginBtn.addActionListener(e -> {
            String user = userField.getText();
            String pass = new String(passField.getPassword());

            if (user.equals("prabhav") && pass.equals("123")) {
                frame.dispose(); // close login window
                new GradeGUI();  // open grade calculator
            } else {
                msgLabel.setText("Wrong username or password!");
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
