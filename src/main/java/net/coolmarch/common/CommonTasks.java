/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package net.coolmarch.common;

import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Desktop;
import java.awt.Dialog.ModalityType;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.Robot;
import java.awt.Window;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.URI;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.filechooser.FileSystemView;
import org.jdesktop.swingx.JXLabel;

/**
 *
 * @author salam
 */
public final class CommonTasks {

    public CommonTasks() {

    }

    public static void writeToFile(File file, String text) {
        try {
            Files.write(Paths.get(file.getAbsolutePath()), text.getBytes());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void createTextFile(String text, String fileName) {
        try {
            PrintWriter writer = new PrintWriter(fileName, "UTF-8");
            writer.println(text);
            writer.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public String getBase64UrlSafe(String encodedString) {
        encodedString = encodedString.replaceAll("\\+", "-");
        encodedString = encodedString.replaceAll("/", "_");
        encodedString = encodedString.replaceAll("=", ".");
        return encodedString;
    }

    public static void copy(InputStream input, OutputStream output, int bufferSize) throws IOException {
        byte[] buf = new byte[bufferSize];
        int n = input.read(buf);
        while (n >= 0) {
            output.write(buf, 0, n);
            n = input.read(buf);
        }

        output.flush();
    }

    public static void deleteDirectory(String dir) throws IOException {

        Path path = Paths.get(dir);

        if (!Files.exists(path)) {
            return;
        }

        Files.walk(path)
                .sorted(Comparator.reverseOrder()) // delete children first
                .forEach(p -> {
                    try {
                        Files.delete(p);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                });
    }

    @SuppressWarnings("empty-statement")
    public static void copyFile(File sourceFile, File destFile) throws IOException {

        if (sourceFile == null || destFile == null) {
            throw new IllegalArgumentException("Source or destination file is null");
        }

        if (!sourceFile.exists()) {
            throw new IOException("Source file does not exist: " + sourceFile.getAbsolutePath());
        }

        if (!destFile.exists()) {
            destFile.mkdirs();
            destFile.createNewFile();
        }

        Files.copy(
                sourceFile.toPath(),
                destFile.toPath(),
                StandardCopyOption.REPLACE_EXISTING
        );
    }

    public static void updateView(Component c) {
        c.update(c.getGraphics());
        c.validate();
    }

    public static ArrayList<String> getLinesFromFile(String file) {
        ArrayList<String> lines = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(new File(file)));
            String line = "";
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }

            br.close();

        } catch (IOException ioe) {
            System.out.println(ioe.getMessage());
            JOptionPane.showMessageDialog(null, ioe.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
            JOptionPane.showMessageDialog(null, e.getMessage());
        }

        return lines;
    }

    public static String resize(String str, int w_space_count) {
        int len = str.length();
        int space_length = w_space_count - len;
        for (int i = 0; i <= space_length; i++) {
            str = str + " ";
        }

        return str;
    }

    public static String resizeHtml(String str, int w_space_count) {
        int len = str.length();
        int space_length = w_space_count - len;
        for (int i = 0; i <= space_length; i++) {
            str = str + "&nbsp;";
        }

        return str;
    }

    public static String appendZero(String str, int nLength) {
        int len = str.length();
        int space_length = nLength - len;
        for (int i = 0; i < space_length; i++) {
            str = "0" + str;
        }

        return str;
    }

    public static void msg(String message) {
        JXLabel lb = new JXLabel();
        lb.setLineWrap(true);
        lb.setText(message);
        JOptionPane.showMessageDialog(null, lb);
    }

    public static void openFile(String filePath) {
        if (Desktop.isDesktopSupported()) {
            try {
                File myFile = new File(filePath);
                Desktop.getDesktop().open(myFile);
            } catch (IOException ioe) {
                System.out.println(ioe.getMessage());
            }
        }
    }

    public static void openWebPage(String url) {
       try {
            // 4. Open the browser
            Desktop.getDesktop().browse(new URI(url));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static ArrayList<File> listFiles(String dir) {

        ArrayList<File> fileList = new ArrayList<>();
        Path directory = Paths.get(dir);

        try (Stream<Path> entries = Files.list(directory)) {

            entries.forEach(p -> fileList.add(p.toFile()));

        } catch (IOException e) {
            e.printStackTrace();
        }

        return fileList;
    }

    public ArrayList<File> listFiles(String dir, String type) {
        ArrayList<File> fileList = new ArrayList<>();
        try {
            File f = new File(dir);

            FilenameFilter filter = new FilenameFilter() {
                @Override
                public boolean accept(File f, String name) {
                    // We want to find only .c files
                    return name.endsWith(type);
                }
            };

            // Note that this time we are using a File class as an array,
            // instead of String
            File[] files = f.listFiles(filter);

            // Get the names of the files by using the .getName() method
            for (int i = 0; i < files.length; i++) {
                System.out.println(files[i].getName());
                fileList.add(files[i]);
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        return fileList;
    }

//    public static String getPropertyLine(String prefix) {
//        String durl = "";
//        ArrayList<String> lines = CommonTasks.getLinesFromFile("etc/sys.conf");
//        for (String line : lines) {
//            if (line.startsWith(prefix)) {
//                durl = line.substring(5);
//                break;
//            }
//        }
//
//        return durl;
//    }
    public static String browseFile() {
        File selectedFile = null;
        JFileChooser jfc = new JFileChooser(FileSystemView.getFileSystemView().getHomeDirectory());
        int returnValue = jfc.showOpenDialog(null);
//        jfc.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            selectedFile = jfc.getSelectedFile();
        }

        return selectedFile.getAbsolutePath();
    }

    public static File browseGetImageFile() {
        File selectedFile = null;
        JFileChooser jfc = new JFileChooser(FileSystemView.getFileSystemView().
                getHomeDirectory());
        // Create a filter for text files and images
        FileNameExtensionFilter filter = new FileNameExtensionFilter("jpg", "png");

        // Add the filter to the file chooser
        jfc.setFileFilter(filter);
        int returnValue = jfc.showOpenDialog(null);
//        jfc.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            selectedFile = jfc.getSelectedFile();
        }

        return selectedFile;
    }

    public static File browseGetFile() {
        File selectedFile = null;
        JFileChooser jfc = new JFileChooser(FileSystemView.getFileSystemView().
                getHomeDirectory());
        int returnValue = jfc.showOpenDialog(null);
//        jfc.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            selectedFile = jfc.getSelectedFile();
        }

        return selectedFile;
    }

//    public static void logError(String errorMessage){
//        CommonTasks.msg(errorMessage);
//    }
//    
//    public static void logSuccess(String successMessage){
//        CommonTasks.msg(successMessage);
//    }
    public static String getTextFromFile(String file) {
        String lines = "";
        try {
            BufferedReader br = new BufferedReader(new FileReader(new File(file)));
            String line = "";
            while ((line = br.readLine()) != null) {
                lines += line;
            }

            br.close();

        } catch (IOException ioe) {
            System.out.println(ioe.getMessage());
            JOptionPane.showMessageDialog(null, ioe.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
            JOptionPane.showMessageDialog(null, e.getMessage());
        }

        return lines;
    }

    public static boolean isStringBlank(String str) {
        boolean blank = false;
        if (str != null) {
            if (str.length() == 0) {
                blank = true;
            } else if (str.isBlank()) {
                blank = true;
            } else if (str.isEmpty()) {
                blank = true;
            } else if (str.compareToIgnoreCase("") == 0) {
                blank = true;
            } else if (str.compareToIgnoreCase("null") == 0) {
                blank = true;
            }
        } else {
            blank = true;
        }

        return blank;
    }

    public static boolean isStringBlankOrZero(String str) {
        boolean blank = false;
        if (str != null) {
            if (str.length() == 0) {
                blank = true;
            } else if (str.isBlank()) {
                blank = true;
            } else if (str.isEmpty()) {
                blank = true;
            } else if (str.compareToIgnoreCase("") == 0) {
                blank = true;
            } else if (str.compareToIgnoreCase("null") == 0) {
                blank = true;
            } else if (checkZero(str)) {
                blank = true;
            }
        } else {
            blank = true;
        }

        return blank;
    }

    private static boolean checkZero(String str) {
        boolean zero = false;
        try {
            double d = Double.parseDouble(str);
            if (d == 0) {
                zero = true;
            }
        } catch (Exception e) {

        }

        return zero;
    }

    public static int calculateDaysFrom(Date d) {
        Calendar cal = Calendar.getInstance();
        Date now = new Date();
        long diff = now.getTime() - d.getTime();
        return (int) TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
    }

    public static Date getDateBefore(int days, Date from) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(from);
        cal.add(Calendar.DAY_OF_YEAR, -days);
        return cal.getTime();
    }

    public static Date getDateAfter(int days, Date from) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(from);
        cal.add(Calendar.DAY_OF_YEAR, days);
        return cal.getTime();
    }

    public static void panelToImage(JPanel p, File file) {

        try {
            BufferedImage image = new Robot().createScreenCapture(
                    new Rectangle(p.getLocationOnScreen().x,
                            p.getLocationOnScreen().y,
                            p.getWidth(),
                            p.getHeight()));

            if (!file.exists()) {
                file.createNewFile();
            }

            Graphics2D g2d = (Graphics2D) image.getGraphics();
            String text = "Copyrights Coolmarch Pakistan (facebook.com/coolmarch.net)";
            // initializes necessary graphic properties
//		AlphaComposite alphaChannel = AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.1f);
//		g2d.setComposite(alphaChannel);
            g2d.setColor(Color.LIGHT_GRAY);
            g2d.setFont(new Font("Arial", Font.BOLD, 11));
            FontMetrics fontMetrics = g2d.getFontMetrics();
            Rectangle2D rect = fontMetrics.getStringBounds(text, g2d);

            // calculates the coordinate where the String is painted
            int centerX = (image.getWidth() - (int) rect.getWidth()) / 2;
            int centerY = image.getHeight() - 1;

            // paints the textual watermark
            g2d.drawString(text, centerX, centerY);

            ImageIO.write(image, "png", file);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static ImageIcon resizeIcon(String path, int width, int height) {
        BufferedImage bi = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = bi.createGraphics();
        // Set rendering hints for better quality
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        // Draw the original image onto the new buffered image

        ImageIcon ico = new ImageIcon(path);
        g2d.drawImage(ico.getImage(), 0, 0, width, height, null);
        g2d.dispose();
        return new ImageIcon(bi);
    }

    public static void downloadFile(URL url, String outputFileName) throws IOException {
        try (InputStream in = url.openStream(); ReadableByteChannel rbc
                = Channels.newChannel(in); FileOutputStream fos = new FileOutputStream(outputFileName)) {
            fos.getChannel().transferFrom(rbc, 0, Long.MAX_VALUE);
        }
    }

    public static void importToExcel(JTable tbl) {
        StringBuilder sbf = new StringBuilder();
        for (int i = 0; i < tbl.getRowCount(); i++) {
            for (int j = 0; j < tbl.getColumnCount(); j++) {
                sbf.append("\"" + tbl.getValueAt(i, j) + "\"");
                if (j < tbl.getColumnCount() - 1) {
                    sbf.append('\t');
                }
            }
            sbf.append('\n');
        }

        String str = sbf.toString();

        File file = new File("excel_import.csv");
        CommonTasks.createTextFile(str, "excel_import.csv");
        CommonTasks.openFile(file.getAbsolutePath());

//            stsel = new StringSelection(sbf.toString());
//            clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
//            clipboard.setContents(stsel, stsel);
    }

    public static JDialog showDialog(JPanel panel, String title) {
        Window parentWindow = SwingUtilities.getWindowAncestor(panel);
        JDialog dialog = new JDialog(parentWindow, title, ModalityType.APPLICATION_MODAL);
        dialog.getContentPane().add(panel);
        dialog.setSize(panel.getPreferredSize());
        dialog.pack(); // Size the dialog based on its contents
        dialog.setLocationRelativeTo(parentWindow); // Center the dialog over the parent window
        dialog.setVisible(true); // Show the dialog and block user input to the parent if modal
        return dialog;

    }

    public static JDialog showDialog(JPanel panel, String title, boolean visible) {
        Window parentWindow = SwingUtilities.getWindowAncestor(panel);
        JDialog dialog = new JDialog(parentWindow, title, ModalityType.APPLICATION_MODAL);
        dialog.getContentPane().add(panel);
        dialog.setSize(panel.getPreferredSize());
        dialog.pack(); // Size the dialog based on its contents
        dialog.setLocationRelativeTo(parentWindow); // Center the dialog over the parent window
        dialog.setVisible(visible); // Show the dialog and block user input to the parent if modal
        return dialog;

    }

    public static List<Component> getAllComponents(Container container) {
        Component[] components = container.getComponents();
        List<Component> compList = new ArrayList<>();
        for (Component comp : components) {
            compList.add(comp);
            if (comp instanceof Container) {
                // Recursively add children of nested containers
                compList.addAll(getAllComponents((Container) comp));
            }
        }
        return compList;
    }

}
