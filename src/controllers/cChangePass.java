package controllers;

import models.mUser;
import views.vChangePass;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class cChangePass {
    private final mUser userModel = new mUser();
    private final vChangePass changePassView = new vChangePass();

    public cChangePass(){
        changePassView.setVisible(true);

        this.changePassView.btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchUser();
            }
        });

        this.changePassView.btnChangePass.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                changePass();
            }
        });
    }

    private void searchUser(){
        Map<String, String> data = new HashMap<>();
        data = userModel.getUserDataByEmail(changePassView.txtEmail.getText());

        if(data.get("return").equals("true")){
            changePassView.btnChangePass.setEnabled(true);
            changePassView.txtPass.setEnabled(true);
        }else {
            JOptionPane.showMessageDialog(changePassView, "User not found");
            changePassView.btnChangePass.setEnabled(false);
            changePassView.txtPass.setEnabled(false);
        }
    }

    private void changePass(){
        if(changePassView.txtPass.getText().isEmpty()){
            JOptionPane.showMessageDialog(changePassView, "Please enter a new password");
            return;
        }

        if(userModel.changePass(changePassView.txtEmail.getText(), changePassView.txtPass.getText())){
            JOptionPane.showMessageDialog(changePassView, "Password changed successfully");
            cAdmin adminController = new cAdmin();
            changePassView.dispose();
        }else {
            JOptionPane.showMessageDialog(changePassView, "An error occurred, please try again");
        }
    }
}
