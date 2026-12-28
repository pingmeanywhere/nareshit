package corejava.part3.collections.sequencedCollections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class UnderstandWithList {

    static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(20, 30, 40));

        System.out.println("list = " + list);
        list.addFirst(10);
        list.addLast(50);
        System.out.println("Added in first and last");

        System.out.println("list = " + list);

        System.out.println("list.getFirst() = " + list.getFirst());
        System.out.println("list.getLast() = " + list.getLast());

        System.out.println("list.removeFirst() = " + list.removeFirst());
        System.out.println("list.removeLast() = " + list.removeLast());

        System.out.println("list = " + list);

        List<Integer> reversedList = list.reversed();
        System.out.println("reversedList = " + reversedList);
    }
}
