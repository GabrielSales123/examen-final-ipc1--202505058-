

package com.mycompany.reproductormusical;

public class ReproductorMusical {

    public static void main(String[] args) {
       Playlist nodo = new Playlist(); 
       nodo.agregarCancion(new Cancion("Artista 1", "Titulo 1", 120));
       nodo.agregarCancion(new Cancion("Artista 2", "Titulo 2", 120));
       nodo.agregarCancion(new Cancion("Artista 3", "Titulo 3", 120));
       nodo.mostrarPlaylist();
       nodo.siguiente();
       nodo.actual.c.reproducir();
       nodo.siguiente();
       nodo.actual.c.reproducir();
       nodo.anterior();
       nodo.eliminar(); 
       nodo.mostrarPlaylist();
    }
}
