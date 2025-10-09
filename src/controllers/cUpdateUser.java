package controllers;

import models.mUser;
import views.vUpdateUser;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class cUpdateUser {
    private final vUpdateUser updateUserView = new vUpdateUser();
    private final mUser userModel = new mUser();
    private boolean userSelected = false;

    public cUpdateUser(){
        updateUserView.setVisible(true);

        //listen for the update button click 👆 event
        this.updateUserView.btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(!userSelected){
                    JOptionPane.showMessageDialog(updateUserView, "Please select a user to update");
                    return;
                }else if(updateUserView.txtName.getText().isEmpty() || updateUserView.txtEmail.getText().isEmpty()){
                    JOptionPane.showMessageDialog(updateUserView, "Please fill all the fields");
                    return;
                }
                addUser();
            }
        });

        this.updateUserView.btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchUser();
            }
        });
    }

    private void searchUser(){
        Map<String, String> data = new HashMap<>();
        data = userModel.getUserDataByEmail(updateUserView.txtSelectedEmail.getText());

        if(data.get("return").equals("true")){
            updateUserView.txtName.setText(data.get("name"));
            updateUserView.txtEmail.setText(data.get("email"));
            updateUserView.cbRole.setSelectedItem(data.get("role"));
            userSelected = true;
        }else {
            JOptionPane.showMessageDialog(updateUserView, "User not found");
            userSelected = false;
        }
    }

    private void addUser(){
        String name = updateUserView.txtName.getText();
        String email = updateUserView.txtEmail.getText();
        String role = updateUserView.cbRole.getSelectedItem().toString();
        String selectedEmail = updateUserView.txtSelectedEmail.getText();

        if (userModel.updateUser(name, email, role, selectedEmail)) {
            JOptionPane.showMessageDialog(updateUserView, "User updated successfully");
            cAdmin admin = new cAdmin();
            updateUserView.dispose();
        } else {
            JOptionPane.showMessageDialog(updateUserView, "An error occurred, please try again");
        }
    }
}
