/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.msconnectaccess;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author CL3-PC09
 */
public class MsConnectAccess {
    
    public static Connection conn(){
        try{
            String url = "jdbc:ucanaccess://C://Users//CL3-PC09//Documents//MyDB.accdb";
            Connection conn = DriverManager.getConnection(url);
            return conn;
        } catch (SQLException e){
            JOptionPane.showMessageDialog(null, e);
        }
        return null;
    }
}
