package views;

import javax.swing.*;

public class vAdmin extends JFrame {
    private JPanel panel;
    public JLabel txtTotLec;
    public JLabel txtTotStu;
    public JLabel txtTotCourse;
    public JLabel txtAvgStuPerCourse;
    private JButton addUserButton;
    private JButton updateUserButton;
    private JButton deleteUserButton;
    public JButton btnLogout;

    public vAdmin() {
        setTitle("Admin");
        setContentPane(panel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        pack();
    }
}
