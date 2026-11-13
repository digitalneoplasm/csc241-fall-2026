/*
 * Might it be better to implement the Dequeue interface??
 */
package dataStructures;

public interface StackInt<E> {
    boolean isEmpty();

    E peek();

    E pop();

    E push(E element);

}
