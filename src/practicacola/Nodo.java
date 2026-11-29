/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicacola;

/**
 *
 * @author Emi
 */
public class Nodo<T> {

    private T dato;
    private Nodo<T> siguiente;

    // Constructor del nodo
    public Nodo(T dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    // Obtiene el dato del nodo
    public T getDato() {
        return dato;
    }

    // Modifica el dato del nodo
    public void setDato(T dato) {
        this.dato = dato;
    }

    // Obtiene el siguiente nodo
    public Nodo<T> getSiguiente() {
        return siguiente;
    }

    // Modifica la referencia al siguiente nodo
    public void setSiguiente(Nodo<T> siguiente) {
        this.siguiente = siguiente;
    }
}
