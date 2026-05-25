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
public class IntegerField extends GeneralTextField{
    private int characterLimit = 0;
//    private String dbTableName = "";
//    private String dbColName = "";
//    private String recordId = "";
//    private String msg = "";
    
    public IntegerField(){
        super();
        setText("");
        addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!((c >= '0') && (c <= '9')
                       
                        || (c == KeyEvent.VK_BACK_SPACE)
                        || (c == KeyEvent.VK_PERIOD)
                        || (c == KeyEvent.VK_DELETE))) {
                    getToolkit().beep();
                    e.consume();
                }
            }
        });
        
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
