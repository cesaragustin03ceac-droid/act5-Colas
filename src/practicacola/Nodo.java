/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicacola;

/**
 *
 * @author Emi
 */
public class Nodo {
    private int dato;
    private Nodo siguiente;

    public Nodo(int x){
        dato=x;
        siguiente=null;
    }

    // Obtiene el dato del nodo
    public int getDato(){
        return dato;
    }

    // Modifica el dato del nodo
    public void setDato(int dato){
        this.dato=dato;
    }

    // Obtiene el siguiente nodo
    public Nodo getSiguiente(){
        return siguiente;
    }

    // Modifica el siguiente nodo
    public void setSiguiente(Nodo siguiente){
        this.siguiente=siguiente;
    }
}
