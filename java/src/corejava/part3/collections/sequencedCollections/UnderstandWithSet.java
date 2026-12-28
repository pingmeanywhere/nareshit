package corejava.part3.collections.sequencedCollections;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.SequencedSet;
import java.util.Set;

public class UnderstandWithSet {

    static void main(String[] args) {
        // Set doesn't inherit Sequenced Collection directly so we can either use SequencedSet or LinkedHashSet
        SequencedSet<Integer> set = new LinkedHashSet<>(Set.of(4, 5, 6));

        System.out.println("set = " + set);

        set.addFirst(0);
        set.addLast(10);
        System.out.println("Elements added at first and last");
        System.out.println("set = " + set);

        System.out.println("set.getFirst() = " + set.getFirst());
        System.out.println("set.getLast() = " + set.getLast());

        System.out.println("set.removeFirst() = " + set.removeFirst());
        System.out.println("set.removeLast() = " + set.removeLast());

        System.out.println("set = " + set);

        SequencedSet<Integer> reversedSet = set.reversed();
        System.out.println("reversedSet = " + reversedSet);

    }
}
