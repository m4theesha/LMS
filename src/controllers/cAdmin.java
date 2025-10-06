package controllers;

import models.mAdmin;
import models.mUser;
import views.vAdmin;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class cAdmin {
    private final vAdmin view = new vAdmin();
    private final mAdmin model = new mAdmin();
    private final mUser modelUser = new mUser();

    public cAdmin() {
        view.setVisible(true);

        view.txtTotLec.setText(String.valueOf(model.getTotalLecturers()));
        view.txtTotStu.setText(String.valueOf(model.getTotalStudents()));
        view.txtTotCourse.setText(String.valueOf(model.getTotalCourses()));
        view.txtAvgStuPerCourse.setText(String.valueOf(model.getAvgPerBatch()));

        this.view.btnLogout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(modelUser.logout()){
                    cUser loginController = new cUser();
                    view.dispose();
                }
            }
        });
    }
}
