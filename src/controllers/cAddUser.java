package controllers;

import models.mUser;
import views.vAddUser;
import views.vLogin;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class cAddUser {
    private final vAddUser addUserView = new vAddUser();
    private final mUser userModel = new mUser();

    public cAddUser() {
        addUserView.setVisible(true);

        //listen for the login button click 👆 event
        this.addUserView.btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addUser();
            }
        });
    }

    private void addUser() {
        String name = addUserView.txtName.getText();
        String email = addUserView.txtEmail.getText();
        String pass = String.valueOf(addUserView.txtPass.getPassword());
        String role = addUserView.cbRole.getSelectedItem().toString();

        if (userModel.addUser(name, email, pass, role)) {
            JOptionPane.showMessageDialog(addUserView, "User added successfully");
            addUserView.dispose();
        } else {
            JOptionPane.showMessageDialog(addUserView, "An error occurred, please try again");
        }
    }
}
