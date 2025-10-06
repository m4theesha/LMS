import com.formdev.flatlaf.FlatLightLaf;
import controllers.cUser;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        //change the theme of the ui
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception e) {
            e.printStackTrace();

        }
        cUser loginController = new cUser();
    }
}
