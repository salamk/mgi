/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package net.coolmarch.common;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CustomCollapsiblePanel extends JPanel implements ActionListener {
    private JButton toggleButton;
    private JPanel contentPanel;
    private boolean isCollapsed = false;

    public CustomCollapsiblePanel(String title, JPanel content) {
        this.setLayout(new BorderLayout());
        this.contentPanel = content;
        
        toggleButton = new JButton(title);
        toggleButton.addActionListener(this);

        // Add the button to the top (NORTH) and the content to the center (CENTER)
        this.add(toggleButton, BorderLayout.NORTH);
        this.add(contentPanel, BorderLayout.CENTER);
        
        // Initially expanded
        setCollapsed(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setCollapsed(!isCollapsed);
    }

    public void setCollapsed(boolean collapse) {
        isCollapsed = collapse;
        contentPanel.setVisible(!collapse);
        // Update the button's text or icon here if needed
        toggleButton.setText(collapse ? "Expand" : "Collapse");
        
        // Revalidate and repaint the container to adjust the layout
        Container parent = getParent();
        if (parent != null) {
            parent.revalidate();
            parent.repaint();
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Collapsible Panel Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout()); // Use a layout manager for the frame

        JPanel panelContent = new JPanel();
        panelContent.add(new JLabel("Secret settings:"));
        panelContent.add(new JTextField(10));
        CustomCollapsiblePanel collapsiblePanel = new CustomCollapsiblePanel("Settings", panelContent);

        frame.add(collapsiblePanel);
        frame.pack();
        frame.setVisible(true);
    }
}
