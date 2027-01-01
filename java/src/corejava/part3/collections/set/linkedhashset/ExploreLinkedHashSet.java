package corejava.part3.collections.set.linkedhashset;

import java.util.LinkedHashSet;
import java.util.List;

public class ExploreLinkedHashSet {

    static void main(String[] args) {

        List<Integer> list = List.of(2, 3, 4, 5, 6);
        LinkedHashSet<Integer> set = new LinkedHashSet<>(list);
        System.out.println("set = " + set);

        System.out.println("set.add(0) = " + set.add(1));
        System.out.println("set = " + set);

        set.removeLast();
        set.addFirst(1);
        System.out.println("set = " + set);

        System.out.println("set.getFirst() = " + set.getFirst());
        System.out.println("set.getLast() = " + set.getLast());

    }
}
