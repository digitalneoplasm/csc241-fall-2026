package dataStructures;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderedLinkedListTest {

    @Test
    void oneElementTest() {
        OrderedLinkedList<String> oll = new OrderedLinkedList<>();

        oll.add("a");

        assertEquals(1, oll.size());
        assertEquals("a", oll.get(0));
    }

    @Test
    void addAtBeginningTest() {
        OrderedLinkedList<String> oll = new OrderedLinkedList<>();
        oll.add("c");

        oll.add("a");

        assertEquals(2, oll.size());
        assertEquals("a", oll.get(0));
        assertEquals("c", oll.get(1));
    }

    @Test
    void addAtEndTest() {
        OrderedLinkedList<String> oll = new OrderedLinkedList<>();
        oll.add("c");
        oll.add("a");

        oll.add("e");

        assertEquals(3, oll.size());
        assertEquals("a", oll.get(0));
        assertEquals("c", oll.get(1));
        assertEquals("e", oll.get(2));
    }

    @Test
    void addInMiddleTest() {
        OrderedLinkedList<String> oll = new OrderedLinkedList<>();
        oll.add("c");
        oll.add("a");
        oll.add("e");

        oll.add("d");

        assertEquals(4, oll.size());
        assertEquals("a", oll.get(0));
        assertEquals("c", oll.get(1));
        assertEquals("d", oll.get(2));
        assertEquals("e", oll.get(3));
    }
}
