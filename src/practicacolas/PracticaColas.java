/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practicacolas;

/**
 *
 * @author ligoh
 */
/*
 * Autor: Rodrigo Hernandez Perez
 * Matrícula: 20251045
*/
public class PracticaColas {

    public static void main(String[] args) {
         Cola<String> cola = new Cola<>();

        System.out.println("=== Prueba 1: cola recién creada ===");
        System.out.println("¿Esta vacia? " + cola.isEmpty());
        System.out.println("Tamaño: " + cola.size());

        System.out.println("\n=== Prueba 2: enqueue (llegan Ana, Luis, Marta) ===");
        cola.enqueue("Ana");
        cola.enqueue("Luis");
        cola.enqueue("Marta");
        System.out.println("Tamaño despues de encolar: " + cola.size());

        System.out.println("\n=== Prueba 3: peek (ver el frente sin sacarlo) ===");
        System.out.println("Frente: " + cola.peek());
        System.out.println("Tamaño (no cambia): " + cola.size());

        System.out.println("\n=== Prueba 4: dequeue (atencion en orden FIFO) ===");
        System.out.println("Atendido: " + cola.dequeue());
        System.out.println("Atendido: " + cola.dequeue());
        System.out.println("Frente actual: " + cola.peek());
        System.out.println("Tamaño: " + cola.size());

        System.out.println("\n=== Prueba 5: encolar despues de desencolar ===");
        cola.enqueue("Pedro");
        System.out.println("Llega Pedro, frente sigue siendo: " + cola.peek());

        System.out.println("\n=== Prueba 6: vaciar la cola ===");
        System.out.println("Atendido: " + cola.dequeue());
        System.out.println("Atendido: " + cola.dequeue());
        System.out.println("¿Esta vacia? " + cola.isEmpty());

        System.out.println("\n=== Prueba 7: dequeue en cola vacia (excepcion) ===");
        try {
            cola.dequeue();
        } catch (IllegalStateException e) {
            System.out.println("Error controlado: " + e.getMessage());
        }
    }
    
}
