
package com.mycompany.reproductormusical;

public class Playlist {
    
    NodoDoble cabeza; 
    NodoDoble cola;
    NodoDoble actual;
    
    public void agregarCancion(Cancion c){
        NodoDoble nuevo = new NodoDoble(c);
        if(cabeza == null){
            cabeza = nuevo; 
            cola = nuevo; 
            actual = nuevo; 
        }else{
            cola.siguiente = nuevo;
            nuevo.anterior = cola;
            cola = nuevo; 
        }
    }
    
    public void siguiente(){
        if(actual.siguiente != null){
            actual = actual.siguiente; 
        }
    }
    
    public void anterior(){
        if(actual.anterior != null){
            actual = actual.anterior; 
        }
    }
    
    public void eliminar(){
        if(cabeza == cola){
            cabeza = null; 
            cola = null; 
            actual = null; 
        }
        
        else if(actual == cabeza){
            cabeza = cabeza.siguiente; 
            cabeza.anterior = null; 
            actual = cabeza; 
        }
        
        else if(actual == cola){
            cola = cola.anterior; 
            cola.siguiente = null; 
            actual = cola; 
        }
        
        else{
            actual.anterior.siguiente = actual.siguiente;
            actual.siguiente.anterior = actual.anterior;
            actual = actual.siguiente;
        }
    }
    
    public void mostrarPlaylist(){
        NodoDoble aux = cabeza; 
        while(aux != null){
            System.out.print(aux.c.getTitulo());
            aux = aux.siguiente; 
        }
    }
}
