/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package net.coolmarch.mgi;

import javax.swing.JFrame;
import javax.swing.UIManager;

/**
 *
 * @author salamk17
 */
public class Mgi {

    public static void main(String[] args) {
        System.out.println("Hello World!");
         try {
            UIManager.setLookAndFeel(new com.jgoodies.looks.plastic.Plastic3DLookAndFeel());
        } catch (Exception e) {
            e.printStackTrace();
        }
         
        MainFrame mf = new MainFrame();
        mf.setExtendedState(JFrame.MAXIMIZED_BOTH);
        mf.setLocationRelativeTo(null);
        mf.setVisible(true);
        
    }
}
