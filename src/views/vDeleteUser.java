package views;

import javax.swing.*;

public class vDeleteUser extends JFrame {
    public JTextField txtEmail;
    public JButton btnSearch;
    private JPanel panel;
    public JButton btnDelete;

    public vDeleteUser() {
        setTitle("Delete User");
        setContentPane(panel);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        pack();
    }
}
