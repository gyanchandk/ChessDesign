package UI;

import javax.swing.*;

public class DisplayPopup {

    DisplayPopup(JPanel panel){
        PopupFactory pf = new PopupFactory();


        JLabel queen = new JLabel("Queen");
        JLabel knight = new JLabel("Knight");

        panel.add(queen);
        panel.add(knight);

       Popup popup =  pf.getPopup(panel,panel,0,0);
       popup.show();

//        Popup popup2 =  pf.getPopup(panel,jp,0,0);
//        popup2.show();


    }
}
