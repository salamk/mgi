/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package net.coolmarch.common;

import java.awt.Color;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author salamk
 */
public class DateField extends GeneralTextField {

    public DateField(String format, String date) {
        setText(getNormalDate(date, format));
        addFocusListener(new FocusAdapter() {
            public void focusLost(FocusEvent fe) {
                String str = getText();
                boolean isValid = isValid(str);
                if (isValid) {
                    fe.getComponent().setForeground(Color.blue);
                } else {
                    fe.getComponent().setForeground(Color.red);
                }
            }
        });
    }
    
    public DateField(Date d){
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        String dt = sdf.format(d);
        setText(dt);
    }
    
    public void setDate(Date d){
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        String dt = sdf.format(d);
        setText(dt);
    }
    
    public Date getDate(){
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        Date d = null;
        try{
            d = sdf.parse(getText());
        }catch(Exception e){
            System.out.println("DateField: value incorrect");
        }
        
        return d;
    }

    public DateField() {
        addFocusListener(new FocusAdapter() {
            public void focusLost(FocusEvent fe) {
                String str = getText();
                boolean isValid = isValid(str);
                if (isValid) {
                    fe.getComponent().setForeground(Color.blue);
                } else {
                    fe.getComponent().setForeground(Color.red);
                }
            }
        });
        
        

//        addFocusListener(new FocusListener() {
//            String initialText = "";
//            String finalText = "";
//
//            public void focusGained(FocusEvent fe) {
//                initialText = getText();
//            }
//
//            public void focusLost(FocusEvent fe) {
//                if (initialText == null) {
//                    initialText = "";
//                }
//
//                finalText = getText();
//
//                if (initialText.compareTo(finalText) == 0) {
//
//                } else {
//                    if (getDbTableName() != null || getDbTableName().length() > 1) {
//                        if (getDbColName() != null || getDbColName().length() > 1) {
//                            if (getRecordId() != null || getRecordId().length() >= 1) {
//                                String query = "UPDATE " + getDbTableName() + " SET "
//                                        + "" + getDbColName() + " = '" + getSqlDate(getText()) + "'"
//                                        + "WHERE ID = " + getRecordId();
//                                System.out.println(query);
//                                setMsg(new GeneralDB().execute(query));
//                                System.out.println(getMsg());
//
//                            }
//                        }
//                    }
//                }
//
//            }
//        });

    }

    public boolean isValid(String dateStr) {
        DateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        sdf.setLenient(false);
        try {
            sdf.parse(dateStr);
        } catch (ParseException e) {
            return false;
        }
        return true;
    }

    public String getNormalDate(String strDate, String format) {
        String date = "";
        SimpleDateFormat sdf = new SimpleDateFormat(format);
        try {
            Date d = sdf.parse(strDate);
            sdf = new SimpleDateFormat("dd-MM-yyyy");
            date = sdf.format(d);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return date;
    }

    public String getSqlDate(String strDate) {
        String date = "";
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        try {
            Date d = sdf.parse(strDate);
            sdf = new SimpleDateFormat("yyyy-MM-dd");
            date = sdf.format(d);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return date;
    }
    
    public void setSqlDate(String strDate) {
        String date = "";
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        try {
            Date d = sdf.parse(strDate);
            sdf = new SimpleDateFormat("yyyy-MM-dd");
            date = sdf.format(d);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        setText(date);
    }
    
     public void setNormalDate(String strDate) {
        String date = "";
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date d = sdf.parse(strDate);
            sdf = new SimpleDateFormat("dd-MM-yyyy");
            date = sdf.format(d);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        
        setText(date);

    }

    
//    private void setSqlDate(){
//        String date = "";
//        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
//        try {
//            Date d = sdf.parse(getText());
//            sdf = new SimpleDateFormat("yyyy-MM-dd");
//            date = sdf.format(d);
//        } catch (Exception e) {
//            System.out.println(e.getMessage());
//        }
//
//        return date;
//    }
//    
//     private String getNormalDate(){
//        String date = "";
//        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
//        try {
//            Date d = sdf.parse(getText());
//            sdf = new SimpleDateFormat("yyyy-MM-dd");
//            date = sdf.format(d);
//        } catch (Exception e) {
//            System.out.println(e.getMessage());
//        }
//
//        return date;
//    }

}
