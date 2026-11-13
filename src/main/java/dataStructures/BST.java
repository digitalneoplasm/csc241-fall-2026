package dataStructures;

public class BST <E extends Comparable<E>> {
    private Node<E> root;
    private int size;

    public BST() {
        size = 0;
    }

    // Insert: Returns a tree with the target inserted.

    Node<E> insert(E target, Node<E> currentNode) {
        // 1) currentNode is null
        //    return new node with target as data
        if (currentNode == null) {
            return new Node<E>(target, null, null);
        }

        // 2) currentNode's data is equal to target
        //    return currentNode.
        if (currentNode.data.equals(target)) {
            return currentNode;
        }

        // 3) target is less than current node's data
        //    return the result of inserting target in the left subtree.
        if (target.compareTo(currentNode.data) < 0) {
            // Give me a new left subtree with this done.
            currentNode.left = insert(target, currentNode.left);
            return currentNode;
        }

        // 4) target is greater than current node's data
        //    return the result of inserting target in the right subtree.
        if (target.compareTo(currentNode.data) > 0) {
            currentNode.right = insert(target, currentNode.right);
            return currentNode;
        }

        return null;
    }

    private static class Node<E> {
        private E data;
        private Node<E> left;
        private Node<E> right;

        public Node(E data, Node<E> left, Node<E> right) {
            this.data = data;
            this.left = left;
            this.right = right;
        }
    }

}
