package views;

import javax.swing.*;

public class vAdmin extends JFrame {
    private JPanel panel;
    public JLabel txtTotLec;
    public JLabel txtTotStu;
    public JLabel txtTotCourse;
    public JLabel txtAvgStuPerCourse;
    public JButton addUserButton;
    public JButton updateUserButton;
    public JButton deleteUserButton;
    public JButton btnLogout;
    public JButton changePassButton;
    private JButton viewCoursesButton;

    public vAdmin() {
        setTitle("Admin");
        setContentPane(panel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        pack();
    }
}
