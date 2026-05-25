/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package net.coolmarch.common;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JTextField;

/**
 *
 * @author salamk
 */
public class GenderField extends GeneralTextField {

    public GenderField() {
        addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent evt) {
                char c = evt.getKeyChar();

                if (c == 'M' || c == 'm') {
                    evt.consume();
                    setText("MALE");
                } else if (c == 'F' || c == 'f') {
                    evt.consume();
                    setText("FEMALE");
                } else if (c == 'O' || c == 'o') {
                    setText("OTHER");
                } else {
                    evt.consume();
                    setText("");
                }
            }

        }
        );

    }

}
