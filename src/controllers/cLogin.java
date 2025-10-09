package controllers;

import models.mUser;
import views.vLogin;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.prefs.Preferences;

public class cLogin {
    private final vLogin loginView = new vLogin();
    private final mUser userModel = new mUser();

    Preferences prefs = Preferences.userRoot().node("LMS");

    public cLogin() {

        String rememberedEmail = prefs.get("email", null);

        if (rememberedEmail != null && userModel.checkUser(rememberedEmail)) {
            remembered();
            return;
        }

        loginView.setVisible(true);
        //listen for the login button click 👆 event
        this.loginView.btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                login();
            }
        });
    }

    private void remembered() {
        String rememberedEmail = prefs.get("email", null);

        if (rememberedEmail != null) {
            switch (userModel.getRole()) {
                case "admin" :
                    cAdmin admin = new cAdmin();
                    this.loginView.dispose();
                    break;
                case "lecturer" :
                    JOptionPane.showMessageDialog(loginView, "Successfully logged in as lecturer");
                    break;
                case "student" :
                    JOptionPane.showMessageDialog(loginView, "Successfully logged in as student");
                    break;
                default :
                    JOptionPane.showMessageDialog(loginView, "An error occurred, please try again");
            }
        }
    }

    private void login() {
        String email = loginView.txtEmail.getText();
        String pass = loginView.txtPass.getText();
        boolean remember = loginView.checkRememberMe.isSelected();

        if (email.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(loginView, "Please fill all the fields");
            return;
        }

        //try to authenticate 🔑 user and return if it fails ❌ else continue the program
        if (!userModel.auth(email, pass)) {
            JOptionPane.showMessageDialog(loginView, "Login Failed");
            return;
        }

        if(remember){
            prefs.put("email", email);
        }else{
            prefs.remove("email");
        }
        //if a user exists with the given creds ✅
        switch (userModel.getRole()) {
            case "admin" :
                cAdmin admin = new cAdmin();
                this.loginView.dispose();
                break;
            case "lecturer" :
                JOptionPane.showMessageDialog(loginView, "Successfully logged in as lecturer");
                break;
            case "student" :
                JOptionPane.showMessageDialog(loginView, "Successfully logged in as student");
                break;
            default :
                JOptionPane.showMessageDialog(loginView, "An error occurred, please try again");
        }
    }
}
