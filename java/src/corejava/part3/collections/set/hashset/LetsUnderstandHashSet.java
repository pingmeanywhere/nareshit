package corejava.part3.collections.set.hashset;

import java.util.HashSet;
import java.util.Set;

public class LetsUnderstandHashSet {

    static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>(Set.of(1, 3, 4, 6, 7));

        System.out.println("set = " + set);

        System.out.println("set.add(6) = " + set.add(6));
        System.out.println("set.remove(7) = " + set.remove(7));
        System.out.println("set.contains(6) = " + set.contains(6));

        System.out.println("set.size() = " + set.size());
        System.out.println("set.isEmpty() = " + set.isEmpty());

        set.clear();
        System.out.println("set = " + set);

    }
}
