/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package net.coolmarch.common;

import java.awt.Color;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 *
 * @author salamk
 */
public class CnicField extends PlaceholderTextField {
    
    private final int characterLimit = 13;
    
    public CnicField() {
        super(13);
        setText("");
        addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!((c >= '0') && (c <= '9')
                        || (c == KeyEvent.VK_BACK_SPACE)
                        || (c == KeyEvent.VK_DELETE))) {
                    getToolkit().beep();
                    e.consume();
                }
            }
        });

        addFocusListener(new FocusAdapter() {
            public void focusLost(FocusEvent fe) {
                int length = getText().length();
                if (length == 13) {
                    setForeground(new Color(0, 74, 8));
                } else if (length == 0) {
                    setForeground(Color.blue);
                } else {
                    setForeground(Color.red);
                }
            }
        });
    }

    public int getCharacterLimit() {
        return characterLimit;
    }

    public void setCharacterLimit(int characterLimit) {
        setLimit(characterLimit);
    }

}
