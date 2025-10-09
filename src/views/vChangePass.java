package views;

import javax.swing.*;

public class vChangePass extends JFrame {
    public JTextField txtEmail;
    private JPanel panel;
    public JButton btnSearch;
    public JPasswordField txtPass;
    public JButton btnChangePass;

    public vChangePass() {
        setTitle("Change password");
        setContentPane(panel);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        pack();
    }
}
