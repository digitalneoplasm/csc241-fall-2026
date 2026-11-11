package dataStructures;

import java.util.Queue;

public class QueueLL<E> {

    protected Node<E> head;
    protected int size;

    public QueueLL() {
        size = 0;
    }

    // queue methods!
    //Shoot! 





    private void addFirst(E element) {
        Node<E> newNode = new Node(element, head);
        head = newNode;
        size++;
    }







    private void add(int index, E element) {
        if(index == 0){
            addFirst(element);
        } else {
            Node<E> nodeBeforeIndex = getNodeAtIndex(index - 1);
            Node<E> newNode = new Node<>(element, nodeBeforeIndex.next);
            nodeBeforeIndex.next = newNode;
            size++;
        }

    }

    private Node<E> getNodeAtIndex(int i){
        // I can be from 0 to size-1.
        if (i >= 0 && i <= size-1) {
            // Track two things:
            int j = 0;
            Node<E> currentNode = head;

            while (j < i) {
                j++;
                currentNode = currentNode.next;
            }
            return currentNode;
        }
        throw new IndexOutOfBoundsException();
    }





    protected static class Node<E> {
        protected E data;
        protected Node<E> next;

        public Node(E data, Node<E> next){
            this.data = data;
            this.next = next;
        }
    }
}
