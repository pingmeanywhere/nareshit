package corejava.part3.collections.sequencedCollections;

import java.util.*;

public class UnderstandWithMap {

    static void main(String[] args) {
        SequencedMap<Integer, String> map = new LinkedHashMap<>();
        map.put(2, "Hello");
        map.put(3, "How");

        System.out.println("map = " + map);

        System.out.println("map.putFirst(0, \"Hey\") = " + map.putFirst(0, "Hey"));
        System.out.println("map.putLast(5, \"Why\") = " + map.putLast(5, "Why"));

        System.out.println("map = " + map);

        System.out.println("map.firstEntry() = " + map.firstEntry());
        System.out.println("map.lastEntry() = " + map.lastEntry());

        System.out.println("map.pollFirstEntry() = " + map.pollFirstEntry());
        System.out.println("map.pollLastEntry() = " + map.pollLastEntry());

        System.out.println("map = " + map);

        SequencedMap<Integer, String> reversedMap = map.reversed();
        System.out.println("reversedMap = " + reversedMap);

        SequencedSet<Integer> sequencedKeySet = map.sequencedKeySet();
        System.out.println("sequencedKeySet = " + sequencedKeySet);

        SequencedCollection<String> sequencedValueSet = map.sequencedValues();
        System.out.println("sequencedValueSet = " + sequencedValueSet);

        SequencedSet<Map.Entry<Integer, String>> sequencedEntrySet = map.sequencedEntrySet();
        System.out.println("sequencedEntrySet = " + sequencedEntrySet);

    }
}
