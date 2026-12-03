package corejava.part3.collections.stack;

import java.util.Stack;

public class IntroductionToVector {

    static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        // 1. push() - Adds elements to the Stack
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Stack: " + stack);

        // 2. peek() - Returns the top element without removing it
        System.out.println("Top Element: " + stack.peek());

        // 3. search() - Returns position from the top (1-based)
        System.out.println("Position of 20: " + stack.search(20));

        // 4. pop() - Removes and returns the top element
        System.out.println("Removed Element: " + stack.pop());
        System.out.println("Stack after pop: " + stack);

        // 5. empty() - Checks whether the Stack is empty
        System.out.println("Is Stack Empty? " + stack.empty());
    }

}

//
//class MyStack<T> extends Vector<T> {
//    // This is the internal design of stack would be
//    public T peek() {
//        return get(0);
//    }
//}
