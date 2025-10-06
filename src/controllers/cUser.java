package controllers;

import models.mUser;
import views.vLogin;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.prefs.Preferences;

public class cUser {
    private final vLogin view = new vLogin();
    private final mUser model = new mUser();

    Preferences prefs = Preferences.userRoot().node("LMS");

    public cUser() {

        String rememberedEmail = prefs.get("email", null);

        if (rememberedEmail != null && model.checkUser(rememberedEmail)) {
            remembered();
            return;
        }

        view.setVisible(true);
        //listen for the login button click 👆 event
        this.view.btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                login();
            }
        });
    }

    private void remembered() {
        String rememberedEmail = prefs.get("email", null);

        if (rememberedEmail != null) {
            switch (model.getRole()) {
                case "admin" :
                    cAdmin admin = new cAdmin();
                    this.view.dispose();
                    break;
                case "lecturer" :
                    JOptionPane.showMessageDialog(view, "Successfully logged in as lecturer");
                    break;
                case "student" :
                    JOptionPane.showMessageDialog(view, "Successfully logged in as student");
                    break;
                default :
                    JOptionPane.showMessageDialog(view, "An error occurred, please try again");
            }
        }
    }

    private void login() {
        String email = view.txtEmail.getText();
        String pass = view.txtPass.getText();
        boolean remember = view.checkRememberMe.isSelected();

        if (email.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Please fill all the fields");
            return;
        }

        //try to authenticate 🔑 user and return if it fails ❌ else continue the program
        if (!model.auth(email, pass)) {
            JOptionPane.showMessageDialog(view, "Login Failed");
            return;
        }

        if(remember){
            prefs.put("email", email);
        }else{
            prefs.remove("email");
        }
        //if a user exists with the given creds ✅
        switch (model.getRole()) {
            case "admin" :
                cAdmin admin = new cAdmin();
                this.view.dispose();
                break;
            case "lecturer" :
                JOptionPane.showMessageDialog(view, "Successfully logged in as lecturer");
                break;
            case "student" :
                JOptionPane.showMessageDialog(view, "Successfully logged in as student");
                break;
            default :
                JOptionPane.showMessageDialog(view, "An error occurred, please try again");
        }
    }
}
