package dataStructures;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StackLLTests {

    @Test
    public void emptyStackLLTests(){
        // arrange
        StackLL<Integer> stack = new StackLL<>();

        // act

        // assert
        assertEquals(true,stack.isEmpty());

    }

    @Test
    public void testForNonEmptyStackLL(){
        // arrange
        StackLL<Integer> stack = new StackLL<>();
        stack.push(325);
        stack.push(622);

        // act
        int poppedOffValue = stack.pop();

        // assert
        assertEquals(622,poppedOffValue);
        assertEquals(325,stack.peek());
        assertEquals(false, stack.isEmpty());


    }


}
