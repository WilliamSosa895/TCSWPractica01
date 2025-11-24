/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.uv.tcsw.practica1;

import java.util.logging.Level;
import java.util.logging.Logger;

public class SingleSampleDos {
    private static SingleSampleDos sin = null;
    
    private SingleSampleDos(){
        Logger.getLogger(SingleSampleDos.class.getName()).log(Level.INFO, "Singleton creado");
    }
    
    public static SingleSampleDos getInstance(){
        if(sin == null){
            sin = new SingleSampleDos();
        }
        return sin;
    }
}
