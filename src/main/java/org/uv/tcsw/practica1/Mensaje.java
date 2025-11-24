
package org.uv.tcsw.practica1;

import java.util.logging.Level;
import java.util.logging.Logger;


public abstract class Mensaje {
    protected int c;
    
    public void imprimir(){
        msg();
        Logger.getLogger(Mensaje.class.getName()).log(Level.INFO, "c: {0}", c);
    }
    
    public abstract void msg();
}
