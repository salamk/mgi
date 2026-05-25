/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package net.coolmarch.common;
import javax.swing.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.awt.*;

public class CircleButton extends JButton {
    private Shape circle;
    private Color fgColor = new Color(235,250,235);

    public CircleButton(String label) {
        super(label);
        // Make the button transparent so only the circle shape is visible
        setOpaque(false); 
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        
    }
    
    public CircleButton() {
        super("");
        // Make the button transparent so only the circle shape is visible
        setOpaque(false); 
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
    }

    public Color getFgColor() {
        return fgColor;
    }

    public void setFgColor(Color fgColor) {
        this.fgColor = fgColor;
    }
    

    @Override
    protected void paintComponent(Graphics g) {
        // Draw the circular background
        g.setColor(getFgColor()); // Set the circle color
        g.fillOval(0, 0, getSize().width - 1, getSize().height - 1);
        super.paintComponent(g);
    }

//    @Override
//    public Dimension getPreferredSize() {
//        // Define the preferred size for the button (e.g., a 50x50 circle)
//        return new Dimension(100, 100); 
//    }

    @Override
    public boolean contains(int x, int y) {
        // Check if the given point (x, y) is within the circular area
        if (circle == null || !circle.getBounds().equals(getBounds())) {
            circle = new Ellipse2D.Float(0, 0, getWidth(), getHeight());
        }
        return circle.contains(x, y);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Circle Button Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel = new JPanel();

        // Create the custom circle button
        CircleButton circleButton = new CircleButton("<html>KG1-A</html>");
        circleButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.out.println("Circle clicked!");
            }
        });

        panel.add(circleButton);
        frame.add(panel);
        frame.setSize(300, 150);
        frame.setVisible(true);
    }
}
