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
public class AlphaNumeric extends GeneralTextField {
    private int characterLimit = 0;

    @Override
    public int getCharacterLimit() {
        return characterLimit;
    }

    @Override
    public void setCharacterLimit(int characterLimit) {
        this.characterLimit = characterLimit;
    }
    public AlphaNumeric() {
        addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent evt) {
                char c = evt.getKeyChar();

                if (!Character.isWhitespace(c)) {
                    evt = evt;
                } else {
                    evt.consume();
                }
            }

        }
        );

    }
}
