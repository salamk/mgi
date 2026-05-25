/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package net.coolmarch.common;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.JLabel;

/**
 *
 * @author salamk
 */
public class Hyperlink extends JLabel {

    public Hyperlink() {
        this.setForeground(Color.blue);
        this.setBackground(Color.yellow);
        this.setBorder(BorderFactory.createEmptyBorder(3, 3, 3, 3));
        setOpaque(true);
        

        addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent me) {
                Component c = me.getComponent();
                c.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }

            public void mouseExited(MouseEvent me) {
                Component c = me.getComponent();
                c.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }
        });
    }

}
