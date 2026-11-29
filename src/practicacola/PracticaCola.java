/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practicacola;
import java.util.Scanner;
/**
 *
 * @author Emi
 */
public class PracticaCola {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Crea una cola de numeros enteros
        Cola<Integer> cola = new Cola<Integer>();

        int opcion;
        int dato;

        // Repite el menu hasta seleccionar salir
        do {

            System.out.println("\n       COLA FIFO");
            System.out.println("1. Encolar");
            System.out.println("2. Desencolar");
            System.out.println("3. Consultar frente");
            System.out.println("4. Mostrar cola");
            System.out.println("5. Verificar si está vacía");
            System.out.println("6. Obtener tamaño");
            System.out.println("7. Realizar prueba FIFO");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opción: ");

            opcion = teclado.nextInt();

            try {

                switch (opcion) {

                    case 1:

                        // Inserta un dato
                        System.out.print("Ingresa el dato: ");
                        dato = teclado.nextInt();

                        cola.encolar(dato);

                        System.out.println("Dato agregado correctamente");
                        break;

                    case 2:

                        // Elimina el primer dato
                        dato = cola.desencolar();

                        System.out.println("Dato eliminado: " + dato);
                        break;

                    case 3:

                        // Consulta el primer dato
                        System.out.println("Frente: "
                                + cola.consultarFrente());
                        break;

                    case 4:

                        // Muestra toda la cola
                        cola.mostrarCola();
                        break;

                    case 5:

                        // Verifica si existen elementos
                        if (cola.estaVacia()) {
                            System.out.println("La cola está vacía");
                        } else {
                            System.out.println("La cola contiene elementos");
                        }

                        break;

                    case 6:

                        // Muestra la cantidad de elementos
                        System.out.println("Tamaño: "
                                + cola.getTamanio());
                        break;

                    case 7:

                        // Crea una cola para realizar la prueba FIFO
                        Cola<Integer> prueba = new Cola<Integer>();

                        // Inserta los datos de prueba
                        prueba.encolar(10);
                        prueba.encolar(20);
                        prueba.encolar(30);
                        prueba.encolar(40);

                        System.out.println("Elementos insertados:");
                        prueba.mostrarCola();

                        System.out.println("Orden de salida:");

                        // Elimina los datos en orden de entrada
                        while (!prueba.estaVacia()) {
                            System.out.println(prueba.desencolar());
                        }

                        System.out.println("Cola vacía: "
                                + prueba.estaVacia());

                        break;

                    case 0:

                        System.out.println("Programa finalizado");
                        break;

                    default:

                        System.out.println("Opción incorrecta");
                        break;
                }

            } catch (IllegalStateException e) {

                // Muestra el mensaje de error
                System.out.println(e.getMessage());
            }

        } while (opcion != 0);

        teclado.close();
    }
}