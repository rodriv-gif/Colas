/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicacolas;

/**
 *
 * @author ligoh
 */
/*
 * Implementación de una cola (estructura FIFO) mediante nodos enlazados.
 * Mantiene referencias al frente y al final para encolar y desencolar en O(1).
 * Autor: Rodrigo Hernandez Perez
 * Matrícula: 20251045
 * @param <T> tipo de dato que almacena la cola
 */
public class Cola<T> {
    private Nodo<T> frente;
    private Nodo<T> final_;
    private int tamano;

    // Constructor: crea una cola vacía.
    public Cola() {
        this.frente = null;
        this.final_ = null;
        this.tamano = 0;
    }

    /*
     * Inserta un elemento al final de la cola.
     * @param valor elemento a insertar
     */
    public void enqueue(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);    //se crea el nodo que va guardar el valor
        if (isEmpty()) {
            this.frente = nuevo;                 // primer elemento: es frente y final a la vez
        } else {
            this.final_.setSiguiente(nuevo);     // se engancha después del último actual
        }
        this.final_ = nuevo;                   //el nuevo nudo pasa a ser el ultimo
        this.tamano++;                        //se suma un elemento al contador
    }

    /*
     * Elimina y devuelve el elemento del frente de la cola.
     * return el elemento eliminado
     * throws IllegalStateException si la cola está vacía
     */
    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("La cola está vacía");
        }
        T valor = this.frente.getDato();  //se guarda el dato del frente para luego devolverlo
        this.frente = this.frente.getSiguiente(); // el segundo pasa a ser el nuevo frente
        if (this.frente == null) {               //si la cola quedo vacia se limpia tambien al final
            this.final_ = null;                   // la cola quedó vacía: se limpia también el final
        }
        this.tamano--;
        return valor;
    }

    /*
     * Devuelve el elemento del frente sin eliminarlo.
     * return el elemento del frente
     * throws IllegalStateException si la cola está vacía
     */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("La cola está vacía");
        }
        return this.frente.getDato();  //solo se lee el dato mas no se modifica la cola
    }

    /*
     * Indica si la cola no contiene elementos.
     * return true si la cola está vacía, false en caso contrario
     */
    public boolean isEmpty() {
        return this.frente == null;   //sin frente significa que no hay elementos
    }

    /*
     * Devuelve la cantidad de elementos de la cola.
     * return número de elementos
     */
    public int size() {
        return this.tamano;  //devuelve le contador de elementos
    }
}
