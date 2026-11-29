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
 * Nodo de una estructura enlazada: guarda un dato y la referencia al siguiente nodo.
 * Autor: Rodrigo Hernandez Perez
 * Matrícula: 20251045
*/
public class Nodo<T> {
    
    private T dato;
    private Nodo<T> siguiente;

    // Constructor crea un nodo con el dato indicado y sin siguiente.
    public Nodo(T dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public T getDato() {
        return dato;
    }

    public void setDato(T dato) {
        this.dato = dato;
    }

    public Nodo<T> getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nodo<T> siguiente) {
        this.siguiente = siguiente;
    }
}
