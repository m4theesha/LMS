package views;

import javax.swing.*;

public class vAddUser extends JFrame {
    public JTextField txtName;
    private JPanel panel;
    public JTextField txtEmail;
    public JPasswordField txtPass;
    public JComboBox cbRole;
    public JButton btnAdd;

    public vAddUser() {
        setTitle("Add User");
        setContentPane(panel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        pack();
    }
}
