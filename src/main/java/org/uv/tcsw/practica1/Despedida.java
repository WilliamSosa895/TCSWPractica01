/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.uv.tcsw.practica1;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Despedida extends Mensaje{
    
    @Override
    public void msg(){
        Logger.getLogger(Despedida.class.getName()).log(Level.INFO, "Adios mundo...");
    }
}
