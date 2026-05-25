/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package net.coolmarch.common;

import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

/**
 *
 * @author salamk
 */
public class GeneralTextField extends PlaceholderTextField {

    private int characterLimit = 0;

    public GeneralTextField() {
        super();
        addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent fe) {
                GeneralTextField.this.selectAll();
            }

            public void focusLost(FocusEvent fe) {
                GeneralTextField.this.select(-1, 0);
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
