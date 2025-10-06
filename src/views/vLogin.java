package views;

import javax.swing.*;

public class vLogin extends JFrame {
    private JPanel panel;
    public JTextField txtEmail;
    public JButton btnLogin;
    public JPasswordField txtPass;
    public JCheckBox checkRememberMe;

    public vLogin() {
        setTitle("Login");
        setContentPane(panel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        pack();
    }
}
