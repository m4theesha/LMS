package controllers;

import models.mUser;
import views.vDeleteUser;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class cDeleteUser {
    private final mUser userModel = new mUser();
    private final vDeleteUser deleteUserView = new vDeleteUser();

    public cDeleteUser() {
        deleteUserView.setVisible(true);

        this.deleteUserView.btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchUser();
            }
        });

        this.deleteUserView.btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //ask for user confirmation
                int response = JOptionPane.showConfirmDialog(deleteUserView, "Are you sure you want to delete this user?", "Confirm", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
                if(response == JOptionPane.NO_OPTION){
                    return;
                }
                deleteUser();
            }
        });
    }

    private void searchUser(){
        Map<String, String> data = new HashMap<>();
        data = userModel.getUserDataByEmail(deleteUserView.txtEmail.getText());

        if(data.get("return").equals("true")){
            deleteUserView.btnDelete.setEnabled(true);
        }else {
            JOptionPane.showMessageDialog(deleteUserView, "User not found");
            deleteUserView.btnDelete.setEnabled(false);
        }
    }

    private void deleteUser(){
        if(userModel.deleteUser(deleteUserView.txtEmail.getText())){
            JOptionPane.showMessageDialog(deleteUserView, "User deleted successfully");
            cAdmin adminController = new cAdmin();
            deleteUserView.dispose();
        }else {
            JOptionPane.showMessageDialog(deleteUserView, "An error occurred, please try again");
        }
    }
}
