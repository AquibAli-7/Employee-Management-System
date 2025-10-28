package employee.management.system;

import javax.swing.*;
import java.awt.*;

public class Splash extends JFrame {

    Splash(){

        //image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/front.gif"));
        Image i2 =i1.getImage().getScaledInstance(1170,650,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2); //Converts the scaled Image back to an ImageIcon so it can be displayed in a JLabel.
        JLabel image=new JLabel(i3);     //Creates a JLabel and display the image on JFrame.
        image.setBounds(0,0,1170,650); //Sets the position and size of the image label.
        add(image);

        //frame
        setSize(1170,650);
        setLocation(200,50);
        setLayout(null); //After calling setLayout(null);, you must manually set the position
        setVisible(true);

       try{
           Thread.sleep(5000);
           setVisible(false);
           new Login();
       }catch (Exception e){
           e.printStackTrace();
       }

    }

    public static void main(String[] args) {
        new Splash();
    }
}
