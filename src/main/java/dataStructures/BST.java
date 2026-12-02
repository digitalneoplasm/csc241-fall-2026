package dataStructures;

public class BST <E extends Comparable<E>> {
    private Node<E> root;
    private int size;

    public BST() {
        size = 0;
    }

    public boolean find(E target) {
        return find(target, root);
    }

    // Find: returns true if present, false if not.
    private boolean find(E target, Node<E> currentNode) {
        // 1) currentNode is null
        //    We didn't find it. Return false.
        if (currentNode == null) {
            return false;
        }

        // 2) currentNode's data is equal to target
        //    We found it. Return true.
        if (currentNode.data.equals(target)) {
            return true;
        }

        // 3) target is less than current node's data
        //    return the result of doing find in the left subtree.
        if (target.compareTo(currentNode.data) < 0) {
            return find(target, currentNode.left);
        }

        // 4) target is greater than current node's data
        //    return the result of inserting target in the right subtree.
        if (target.compareTo(currentNode.data) > 0) {
            return find(target, currentNode.right);
        }

        return false;
    }

    public void insert(E target) {
        root = insert(target, root);
    }

    // Insert: Returns a tree with the target inserted.
    private Node<E> insert(E target, Node<E> currentNode) {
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

    public String toString() {
        return root.toString();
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

        public String toString() {
            String returnVal = "";
            // append the left subtree's toString.
            if (left != null) returnVal += left.toString() + " ";
            // append data's toString
            returnVal += data.toString() + " ";
            // append the right subtree's toString.
            if (right != null) returnVal += right.toString() + " ";
            return returnVal;
        }
    }

    static void main() {
        BST<Integer> bst = new BST<>();
        bst.insert(100);
        bst.insert(90);
        bst.insert(80);
        bst.insert(95);
        bst.insert(150);
        bst.insert(125);
        bst.insert(175);
        bst.insert(185);

        System.out.println("100 " + bst.find(100));
        System.out.println("95 " + bst.find(95));
        System.out.println("199 " + bst.find(199));

        System.out.println(bst);
    }

}
