/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.uv.tcsw.practica1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ConexionDB {
    private static ConexionDB db = null;
    
    public static ConexionDB getInstance(){
        if(db == null)
            db = new ConexionDB();
        return db;
    }
    
    private String url = "jdbc:postgresql://localhost:5432/midb";
    private String usr = "postgres";
    private String pwd = "postgres";
    
    private Connection con=null;
    
    private ConexionDB(){
        try{
        con = DriverManager.getConnection(url, usr, pwd);
            Logger.getLogger(ConexionDB.class.getName()).log(Level.INFO, "Se conectó");
            
        } catch(SQLException ex){
            Logger.getLogger(ConexionDB.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public boolean excecute(String sql){
        Statement st = null;
        try {
            st = con.createStatement();    
            st.execute(sql);
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ConexionDB.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
        finally{
            try {
                if(st != null)
                   st.close();
            } catch (SQLException ex) {
                Logger.getLogger(ConexionDB.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
}
