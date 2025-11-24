/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.uv.tcsw.practica1;

import java.util.logging.Level;
import java.util.logging.Logger;

public class TCSWPractica1 {
    
    
    public static void main(String[] args) {
        
        ConexionDB con = ConexionDB.getInstance();
      
        String sql = "INSERT INTO users (username) VALUES ('gael')";
        
        boolean estado = con.excecute(sql);
        
        if(estado){
            Logger.getLogger(TCSWPractica1.class.getName()).log(Level.INFO, "Se guardó");
        }else{
            Logger.getLogger(TCSWPractica1.class.getName()).log(Level.INFO, "No se guardó");
        }
        
    }
}
