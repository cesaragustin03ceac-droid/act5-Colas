/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicacola;

/**
 *
 * @author Emi
 */
public class Cola {
    private int tamanio;
    private Nodo frente, fin;

    public Cola(){
        tamanio=0;
        frente=null;
        fin=null;
    }

    // Verifica si la cola esta vacia
    public boolean estaVacia(){
        return frente == null;
    }

    // Obtiene la cantidad de elementos de la cola
    public int getTamanio(){
        return tamanio;
    }

    // Muestra los elementos de la cola
    public String toString(){
        String res="";
        Nodo aux=frente;
        while(aux!=null){
            res+="["+aux.getDato()+"]->";
            aux=aux.getSiguiente();
        }
        res+="null";
        return res;
    }

    // Inserta un dato al final de la cola
    public void encolar(int valor){
        Nodo nuevo = new Nodo(valor);
        if(estaVacia()){
            frente=nuevo;
            fin=nuevo;
        }else{
            fin.setSiguiente(nuevo);
            fin=nuevo;
        }
        tamanio++;
    }

    // Elimina el primer dato de la cola
    public int desencolar(){
        if(estaVacia()){
            throw new IllegalStateException("No se puede eliminar con la cola vacia");
        }

        int dato=frente.getDato();

        // Verifica si solo queda un elemento
        if(tamanio==1){
            frente=null;
            fin=null;
        }else{
            frente=frente.getSiguiente();
        }

        tamanio--;
        return dato;
    }

    // Obtiene el primer dato sin eliminarlo
    public int consultarFrente(){
        if(estaVacia()){
            throw new IllegalStateException("La cola esta vacia");
        }
        return frente.getDato();
    }
}