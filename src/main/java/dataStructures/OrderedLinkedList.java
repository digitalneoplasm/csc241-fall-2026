/*
Plan: Create a class OrderedLinkedList that extends LinkedList and overrides the add method to maintain the order of elements.

The add method should insert the new element in the correct position to keep the list sorted.
- If the new element is less than the head, add it at the beginning of the list.
- Iterate through the list to find the node we will add our new element after.
  (That is current.next's data is greater than the new element)
- If we reach the end of the list (current's next is null), add the element at the end.

We should stop the user from calling the existing addFirst and add at index methods.
 */

package dataStructures;

// E must implement the Comparable interface.
public class OrderedLinkedList<E extends Comparable<E>> extends LinkedList<E> {

    public OrderedLinkedList() {
        super();
    }

    public void add(E data) {
        if (head == null || data.compareTo(head.data) < 0) {
            super.addFirst(data);
            return;
        }

        Node<E> currentNode = head;
        while (currentNode.next != null && data.compareTo(currentNode.next.data) > 0) {
            currentNode = currentNode.next;
        }

        Node<E> newNode = new Node(data, currentNode.next);
        currentNode.next = newNode;
        size++;
    }

    @Override
    public void addFirst(E element) {
        throw new UnsupportedOperationException();
    }

    public void add(int index, E element) {
        throw new UnsupportedOperationException();
    }

}
