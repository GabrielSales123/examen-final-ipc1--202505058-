
package com.mycompany.reproductormusical;

public class NodoDoble {
    Cancion c; 
    NodoDoble siguiente; 
    NodoDoble anterior; 

        public NodoDoble(Cancion c){
            this.c = c; 
            this.siguiente = null; 
            this.anterior = null; 
        }

}
