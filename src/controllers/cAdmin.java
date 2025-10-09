package controllers;

import models.mAdmin;
import models.mUser;
import views.vAdmin;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class cAdmin {
    private final vAdmin view = new vAdmin();
    private final mAdmin adminModel = new mAdmin();
    private final mUser modelUser = new mUser();

    public cAdmin() {
        view.setVisible(true);

        view.txtTotLec.setText(String.valueOf(adminModel.getTotalLecturers()));
        view.txtTotStu.setText(String.valueOf(adminModel.getTotalStudents()));
        view.txtTotCourse.setText(String.valueOf(adminModel.getTotalCourses()));
        view.txtAvgStuPerCourse.setText(String.valueOf(adminModel.getAvgPerBatch()));
        //listen for the logout button click 👆 event
        this.view.btnLogout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(modelUser.logout()){
                    cLogin loginController = new cLogin();
                    view.dispose();
                }
            }
        });
        //listen for the add user button click 👆 event
        this.view.addUserButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cAddUser addUserController = new cAddUser();
            }
        });

        //listen for the update user button click 👆 event
        this.view.updateUserButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cUpdateUser updateUserController = new cUpdateUser();
                view.dispose();
            }
        });

        //listen for the delete user button click 👆 event
        this.view.deleteUserButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cDeleteUser updateUserController = new cDeleteUser();
                view.dispose();
            }
        });

        //listen for the delete user button click 👆 event
        this.view.changePassButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cChangePass changePassController = new cChangePass();
                view.dispose();
            }
        });
    }
}
