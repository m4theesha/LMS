package views;

import javax.swing.*;

public class vUpdateUser extends JFrame {
    private JPanel panel;
    public JTextField txtName;
    public JTextField txtEmail;
    public JComboBox cbRole;
    public JButton btnUpdate;
    public JTextField txtSelectedEmail;
    public JButton btnSearch;

    public vUpdateUser() {
        setTitle("Update User");
        setContentPane(panel);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        pack();
    }
}
