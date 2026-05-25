/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package net.coolmarch.common;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 *
 * @author salamk
 */
public class AlphaField extends GeneralTextField {

    private int characterLimit = 0;

    
    public AlphaField() {
        addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent evt) {
                char c = evt.getKeyChar();

                if (Character.isLetter(c) || Character.isISOControl(c) || Character.isWhitespace(c)) {
                    evt = evt;
                } else {
                    evt.consume();
                }
            }

        }
        );

    }
    
    @Override
    public int getCharacterLimit() {
        return characterLimit;
    }

    @Override
    public void setCharacterLimit(int characterLimit) {
        setLimit(characterLimit);
    }
    
    
}
