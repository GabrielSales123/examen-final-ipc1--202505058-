
package com.mycompany.reproductormusical;

public abstract class Multimedia {
    private String titulo;
    private int duracion; 
    
    public Multimedia(String titulo, int duracion){
       this.titulo = titulo; 
       this.duracion = duracion; 
    }
    public abstract void reproducir();
    
     public String getTitulo() {
        return titulo;
    }
     
     public int getDuracion() {
        return duracion;
    }

}
