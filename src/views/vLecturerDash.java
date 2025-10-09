package views;

import javax.swing.*;

public class vLecturerDash extends JFrame {
    private JPanel panel;
    public JTable tblCourses;

    public vLecturerDash() {
        setTitle("Lecturer Dashboard");
        setContentPane(panel);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        pack();
    }
}
