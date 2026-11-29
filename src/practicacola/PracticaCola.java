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

    public static void main(String[] args){

        Scanner teclado = new Scanner(System.in);
        Cola cola = new Cola();

        int opcion;
        int dato;

        // Repite el menu hasta seleccionar salir
        do{

            System.out.println("\n       COLAS (QUEUES)");
            System.out.println("1. Encolar");
            System.out.println("2. Desencolar");
            System.out.println("3. Consultar frente");
            System.out.println("4. Mostrar cola");
            System.out.println("5. Verificar si esta vacia");
            System.out.println("6. Obtener tamanio");
            System.out.println("7. Mostrar orden FIFO");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opcion: ");

            opcion=teclado.nextInt();

            try{

                switch(opcion){

                    case 1:

                        // Inserta un dato
                        System.out.print("Ingresa el dato: ");
                        dato=teclado.nextInt();
                        cola.encolar(dato);
                        System.out.println("Dato agregado correctamente");
                        break;

                    case 2:

                        // Elimina el primer dato
                        dato=cola.desencolar();
                        System.out.println("Dato eliminado: "+dato);
                        break;

                    case 3:

                        // Consulta el primer dato
                        System.out.println("Frente: "+cola.consultarFrente());
                        break;

                    case 4:

                        // Muestra los elementos de la cola
                        System.out.println(cola.toString());
                        break;

                    case 5:

                        // Verifica si la cola esta vacia
                        if(cola.estaVacia()){
                            System.out.println("La cola esta vacia");
                        }else{
                            System.out.println("La cola contiene elementos");
                        }
                        break;

                    case 6:

                        // Obtiene la cantidad de elementos
                        System.out.println("Tamanio: "+cola.getTamanio());
                        break;

                    case 7:

                        // Muestra el orden de salida FIFO
                        if(cola.estaVacia()){
                            System.out.println("La cola esta vacia");
                        }else{
                            System.out.println("Orden FIFO:");
                            System.out.println(cola.toString());
                            System.out.println("Primero en salir: "+cola.consultarFrente());
                        }
                        break;

                    case 0:

                        System.out.println("Programa finalizado");
                        break;

                    default:

                        System.out.println("Opcion incorrecta");
                        break;
                }

            }catch(IllegalStateException e){

                // Muestra el mensaje de error
                System.out.println(e.getMessage());
            }

        }while(opcion!=0);

        teclado.close();
    }
}