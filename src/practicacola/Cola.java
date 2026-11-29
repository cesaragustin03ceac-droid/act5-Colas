/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicacola;

/**
 *
 * @author Emi
 */
public class Cola<T> {

    private Nodo<T> frente;
    private Nodo<T> finalCola;
    private int tamanio;

    // Constructor de la cola
    public Cola() {
        this.frente = null;
        this.finalCola = null;
        this.tamanio = 0;
    }

    // Inserta un dato al final de la cola
    public void encolar(T dato) {

        Nodo<T> nuevo = new Nodo<T>(dato);

        // Verifica si la cola esta vacia
        if (estaVacia()) {
            frente = nuevo;
        } else {
            finalCola.setSiguiente(nuevo);
        }

        // Actualiza el ultimo nodo
        finalCola = nuevo;

        tamanio++;
    }

    // Elimina el primer dato de la cola
    public T desencolar() {

        if (estaVacia()) {
            throw new IllegalStateException("La cola está vacía");
        }

        // Guarda el dato que se va a eliminar
        T dato = frente.getDato();

        // Mueve el frente al siguiente nodo
        frente = frente.getSiguiente();

        // Verifica si la cola quedo vacia
        if (frente == null) {
            finalCola = null;
        }

        tamanio--;

        return dato;
    }

    // Obtiene el primer dato sin eliminarlo
    public T consultarFrente() {

        if (estaVacia()) {
            throw new IllegalStateException("La cola está vacía");
        }

        return frente.getDato();
    }

    // Verifica si la cola esta vacia
    public boolean estaVacia() {
        return frente == null;
    }

    // Obtiene la cantidad de elementos de la cola
    public int getTamanio() {
        return tamanio;
    }

    // Muestra los elementos de la cola
    public void mostrarCola() {

        if (estaVacia()) {
            System.out.println("La cola está vacía");
            return;
        }

        Nodo<T> aux = frente;

        // Recorre todos los nodos de la cola
        while (aux != null) {
            System.out.print(aux.getDato() + " -> ");
            aux = aux.getSiguiente();
        }

        System.out.println("null");
    }
}
