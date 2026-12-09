package corejava.part3.collections.linkedlist;

import java.util.LinkedList;
import java.util.List;

public class IntroductionToLinkedList {

    static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>(List.of(10, 20, 30));
        System.out.println(list);  // [10, 20, 30]

        list.addFirst(70); // [70, 10, 20, 30]
        list.addLast(5);  // [70, 10, 20, 30, 5]

        System.out.println(list.getFirst()); // 70
        System.out.println(list.getLast());  // 5


        list.removeFirst();   // [10, 20, 30, 5]
        list.removeLast();    // [10, 20, 30]

    }
}
