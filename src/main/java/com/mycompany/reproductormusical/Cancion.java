
package com.mycompany.reproductormusical;


public class Cancion extends Multimedia {
    private String artista; 
    
    public Cancion(String artista, String titulo, int duracion){
        super(titulo, duracion);
        this.artista = artista; 
    }
    
    @Override
    public void reproducir(){
        System.out.println("Título: " + getTitulo());
        System.out.println("Artista: " + artista);
        System.out.println("Duracion: " + getDuracion());
    }
    
}
