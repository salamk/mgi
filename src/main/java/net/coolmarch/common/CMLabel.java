/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package net.coolmarch.common;

import java.awt.Font;
import javax.swing.JLabel;

/**
 *
 * @author salamk17
 */
public class CMLabel extends JLabel{
    
    public static final Font MONOSPACE07 = new Font(Font.MONOSPACED, Font.PLAIN, 7);
    public static final Font MONOSPACE09 = new Font(Font.MONOSPACED, Font.PLAIN, 9);
    public static final Font MONOSPACE11 = new Font(Font.MONOSPACED, Font.PLAIN, 11);
    public static final Font MONOSPACE13 = new Font(Font.MONOSPACED, Font.PLAIN, 13);
    public static final Font MONOSPACE15 = new Font(Font.MONOSPACED, Font.PLAIN, 15);
    public static final Font MONOSPACE17 = new Font(Font.MONOSPACED, Font.PLAIN, 17);
    
    public static final Font MONOSPACE07B = new Font(Font.MONOSPACED, Font.BOLD, 7);
    public static final Font MONOSPACE09B = new Font(Font.MONOSPACED, Font.BOLD, 9);
    public static final Font MONOSPACE11B = new Font(Font.MONOSPACED, Font.BOLD, 11);
    public static final Font MONOSPACE13B = new Font(Font.MONOSPACED, Font.BOLD, 13);
    public static final Font MONOSPACE15B = new Font(Font.MONOSPACED, Font.BOLD, 15);
    public static final Font MONOSPACE17B = new Font(Font.MONOSPACED, Font.BOLD, 17);
    
    public static final Font SERIF07 = new Font(Font.SERIF, Font.PLAIN, 7);
    public static final Font SERIF09 = new Font(Font.SERIF, Font.PLAIN, 9);
    public static final Font SERIF11 = new Font(Font.SERIF, Font.PLAIN, 11);
    public static final Font SERIF13 = new Font(Font.SERIF, Font.PLAIN, 13);
    public static final Font SERIF15 = new Font(Font.SERIF, Font.PLAIN, 15);
    public static final Font SERIF17 = new Font(Font.SERIF, Font.PLAIN, 17);
    public static final Font SERIF07B = new Font(Font.SERIF, Font.BOLD, 7);
    public static final Font SERIF09B = new Font(Font.SERIF, Font.BOLD, 9);
    public static final Font SERIF11B = new Font(Font.SERIF, Font.BOLD, 11);
    public static final Font SERIF13B = new Font(Font.SERIF, Font.BOLD, 13);
    public static final Font SERIF15B = new Font(Font.SERIF, Font.BOLD, 15);
    public static final Font SERIF17B = new Font(Font.SERIF, Font.BOLD, 17);
    
    public static final Font  SANSSERIF07 = new Font(Font.SANS_SERIF, Font.PLAIN, 7);
    public static final Font  SANSSERIF09 = new Font(Font.SANS_SERIF, Font.PLAIN, 9);
    public static final Font  SANSSERIF11 = new Font(Font.SANS_SERIF, Font.PLAIN, 11);
    public static final Font  SANSSERIF13 = new Font(Font.SANS_SERIF, Font.PLAIN, 13);
    public static final Font  SANSSERIF15 = new Font(Font.SANS_SERIF, Font.PLAIN, 15);
    public static final Font  SANSSERIF17 = new Font(Font.SANS_SERIF, Font.PLAIN, 17);
    
    private String text = "";
    
    public CMLabel(){
        setFont(CMLabel.MONOSPACE11);
        setText(text);
    }
    
    public CMLabel(String text){
        setFont(CMLabel.MONOSPACE11);
        setText(text);
    }
    
    public CMLabel(String text, int length){
        text = CommonTasks.resize(text, length);
        setFont(CMLabel.MONOSPACE11);
        setText(text);
    }
    
    public CMLabel(Font font, String text){
        setFont(font);
        setText(text);
    }
    public CMLabel(Font font, String text, int length){
        text = CommonTasks.resize(text, length);
        setFont(font);
        setText(text);
    }
}
