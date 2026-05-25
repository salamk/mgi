/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package net.coolmarch.common;

/**
 *
 * @author salamk17
 */
import javax.swing.*;
import java.awt.*;

public class CirclePanel extends JPanel {
    public CirclePanel() {
        // Essential: make the square corners transparent
        setOpaque(false); 
        setPreferredSize(new Dimension(25, 150));
    }

    @Override
    protected void paintComponent(Graphics g) {
        // Create a Graphics2D object for better control
        Graphics2D g2 = (Graphics2D) g.create();
        
        // Enable anti-aliasing for smooth edges
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Set the color and fill the circle
        g2.setColor(getBackground());
        g2.fillOval(0, 0, getWidth() - 1, getHeight() - 1);
        
        g2.dispose();
        super.paintComponent(g);
    }
    
    public static void main(String [] args){
        CirclePanel cp = new CirclePanel();
        cp.setLayout(new FlowLayout());
        cp.add(new JLabel("<HTML>Salam<br>Khan Yzai"));
        cp.setBackground(Color.yellow);
        JOptionPane.showMessageDialog(null, cp);
    }
}
