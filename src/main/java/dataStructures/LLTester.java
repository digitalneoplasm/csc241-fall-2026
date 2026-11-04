package dataStructures;

import mediaLibrary.Movie;

public class LLTester {

    static void main() {
        LinkedList<String> ll = new LinkedList<>();

        ll.addFirst("rabbit");
        ll.addFirst("dog");
        ll.addFirst("cat");
        ll.addFirst("chicken");

        System.out.println("Should be chicken cat dog rabbit... " + ll);

        System.out.println("Should be dog ... " + ll.get(2));
        //System.out.println("Get the node ..." + ll.getNodeAtIndex(2)); // doesn't work! yay!



        OrderedLinkedList<Movie> oll = new OrderedLinkedList<>();
        oll.add(new Movie("Intersteller", 2014, "169 minutes"));
        oll.add(new Movie("Iron Lung", 2026, "125 minutes"));
        oll.add(new Movie("The Breakfast Club", 1985, "97 minutes"));
        oll.add(new Movie("Spiderman: Across the Spiderverse", 2023, "140 minutes"));
        oll.add(new Movie("Alien", 1979, "117 minutes"));
        oll.add(new Movie("12 Angry Men", 1957, "96 minutes"));
        oll.add(new Movie("9", 2009, "79 minutes"));
        oll.add(new Movie("*batteries not included", 1987, "106 minutes"));

        System.out.println(oll);

    }
}
