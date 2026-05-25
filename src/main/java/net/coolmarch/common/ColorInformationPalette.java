/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package net.coolmarch.common;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Arrays;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import net.miginfocom.swing.MigLayout;

/**
 *
 * @author salamk17
 */
public class ColorInformationPalette extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ColorInformationPalette.class.getName());
    private static final List<String> COLOR_NAMES = Arrays.asList(
            "IndianRed", "LightCoral", "Salmon", "DarkSalmon", "LightSalmon", "Crimson", "Red", "FireBrick", "DarkRed", "Pink", "LightPink", "HotPink", "DeepPink", "MediumVioletRed", "PaleVioletRed", "LightSalmon", "Coral", "Tomato", "OrangeRed", "DarkOrange", "Orange", "Gold", "Yellow", "LightYellow", "LemonChiffon", "LightGoldenrodYellow", "PapayaWhip", "Moccasin", "PeachPuff", "PaleGoldenrod", "Khaki", "DarkKhaki", "Lavender", "Thistle", "Plum", "Violet", "Orchid", "Fuchsia", "Magenta", "MediumOrchid", "MediumPurple", "RebeccaPurple", "BlueViolet", "DarkViolet", "DarkOrchid", "DarkMagenta", "Purple", "Indigo", "SlateBlue", "DarkSlateBlue", "MediumSlateBlue", "GreenYellow", "Chartreuse", "LawnGreen", "Lime", "LimeGreen", "PaleGreen", "LightGreen", "MediumSpringGreen", "SpringGreen", "MediumSeaGreen", "SeaGreen", "ForestGreen", "Green", "DarkGreen", "YellowGreen", "OliveDrab", "Olive", "DarkOliveGreen", "MediumAquamarine", "DarkSeaGreen", "LightSeaGreen", "DarkCyan", "Teal", "Aqua", "Cyan", "LightCyan", "PaleTurquoise", "Aquamarine", "Turquoise", "MediumTurquoise", "DarkTurquoise", "CadetBlue", "SteelBlue", "LightSteelBlue", "PowderBlue", "LightBlue", "SkyBlue", "LightSkyBlue", "DeepSkyBlue", "DodgerBlue", "CornflowerBlue", "MediumSlateBlue", "RoyalBlue", "Blue", "MediumBlue", "DarkBlue", "Navy", "MidnightBlue", "Cornsilk", "BlanchedAlmond", "Bisque", "NavajoWhite", "Wheat", "BurlyWood", "Tan", "RosyBrown", "SandyBrown", "Goldenrod", "DarkGoldenrod", "Peru", "Chocolate", "SaddleBrown", "Sienna", "Brown", "Maroon", "White", "Snow", "HoneyDew", "MintCream", "Azure", "AliceBlue", "GhostWhite", "WhiteSmoke", "SeaShell", "Beige", "OldLace", "FloralWhite", "Ivory", "AntiqueWhite", "Linen", "LavenderBlush", "MistyRose", "Gainsboro", "LightGray", "Silver", "DarkGray", "Gray", "DimGray", "LightSlateGray", "SlateGray", "DarkSlateGray", "Black"
    );

    /**
     * Creates new form ColorInformationPalette
     */
    public ColorInformationPalette() {
        initComponents();
        setStandardHtmlPanel();
    }

    private void setStandardHtmlPanel() {
        this.pnlStandardColorList.setLayout(new MigLayout());
        int counter = 0;
        for (String name : COLOR_NAMES) {
            counter++;
            JPanel row = new JPanel();
            row.setLayout(new FlowLayout());
            row.add(createColorButton(name));
            row.add(createJColorButton(name));
//            JLabel lb = new JLabel();
//            String labelText = name;
//            labelText = CommonTasks.resize(labelText, 35);
//            lb.setText(labelText);
//            row.add(lb);
                if(counter%6==0){
                    pnlStandardColorList.add(row,"wrap");
                }else{
                    pnlStandardColorList.add(row);
                }

            
        }
    }

    private CircleButton createColorButton(String colorName) {
        Color c = MyColors.getColor(colorName);
        String hex = MyColors.getHex(colorName);

        CircleButton button = new CircleButton(hex);
        button.setPreferredSize(new Dimension(80, 80));
        button.setFgColor(c);
        //button.setOpaque(true);
        ////        button.setBorderPainted(false);

//        button.setForeground(getReadableTextColor(c));

        button.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                if (e.getClickCount() == 2) {
                    copyToClipboard(hex);
                    System.out.println("Copied HEX: " + hex);
                } else if (e.getClickCount() == 1) {
                    copyToClipboard(colorName);
                    System.out.println("Copied NAME: " + colorName);
                }

            }

        });

        return button;
    }

    private JButton createJColorButton(String colorName) {
        Color c = MyColors.getColor(colorName);
        String hex = MyColors.getHex(colorName);

        JButton button = new CircleButton(colorName);
        button.setPreferredSize(new Dimension(150, 70));
        button.setBackground(c);
        button.setOpaque(true);
        button.setBorderPainted(false);

        button.setForeground(getReadableTextColor(c));

        button.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                if (e.getClickCount() == 2) {
                    copyToClipboard(hex);
                    System.out.println("Copied HEX: " + hex);
                } else if (e.getClickCount() == 1) {
                    copyToClipboard(colorName);
                    System.out.println("Copied NAME: " + colorName);
                }

            }

        });

        return button;
    }

    private void copyToClipboard(String text) {

        StringSelection selection = new StringSelection(text);
        Toolkit.getDefaultToolkit()
                .getSystemClipboard()
                .setContents(selection, null);

    }

    private Color getReadableTextColor(Color c) {

        int brightness
                = (c.getRed() * 299
                + c.getGreen() * 587
                + c.getBlue() * 114) / 1000;

        return brightness > 140 ? Color.BLACK : Color.WHITE;

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        pnlStandardColorList = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout pnlStandardColorListLayout = new javax.swing.GroupLayout(pnlStandardColorList);
        pnlStandardColorList.setLayout(pnlStandardColorListLayout);
        pnlStandardColorListLayout.setHorizontalGroup(
            pnlStandardColorListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 765, Short.MAX_VALUE)
        );
        pnlStandardColorListLayout.setVerticalGroup(
            pnlStandardColorListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 557, Short.MAX_VALUE)
        );

        jScrollPane1.setViewportView(pnlStandardColorList);

        jPanel1.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jTabbedPane1.addTab("Standard HTML", jPanel1);

        getContentPane().add(jTabbedPane1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new ColorInformationPalette().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JPanel pnlStandardColorList;
    // End of variables declaration//GEN-END:variables
}
