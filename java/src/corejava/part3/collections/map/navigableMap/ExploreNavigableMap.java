package corejava.part3.collections.map.navigableMap;

import java.util.NavigableMap;
import java.util.TreeMap;

public class ExploreNavigableMap {

    static void main(String[] args) {
        NavigableMap<Integer, String> map = new TreeMap<>();
        map.put(1, "One");
        map.put(2, "Two");
        map.put(3, "Three");
        map.put(4, "Four");
        map.put(5, "Five");
        map.put(6, "Six");

        System.out.println("map = " + map);

        System.out.println("map.lowerKey(4) = " + map.lowerKey(4));
        System.out.println("map.higherKey(4) = " + map.higherKey(4));

        System.out.println("map.floorKey(4) = " + map.floorKey(4));
        System.out.println("map.ceilingKey(4) = " + map.ceilingKey(4));

        System.out.println("map.lowerEntry(3) = " + map.lowerEntry(3));
        System.out.println("map.higherEntry(3) = " + map.higherEntry(3));

        System.out.println("map.floorEntry(3) = " + map.floorEntry(3));
        System.out.println("map.ceilingEntry(3) = " + map.ceilingEntry(3));

        System.out.println("map.firstEntry() = " + map.firstEntry());
        System.out.println("map.lastEntry() = " + map.lastEntry());

        System.out.println("map.pollFirstEntry() = " + map.pollFirstEntry());
        System.out.println("map.pollLastEntry() = " + map.pollLastEntry());

        System.out.println("Now Map = " + map);

        System.out.println("map.descendingMap() = " + map.descendingMap());
        System.out.println("map.navigableKeySet() = " + map.navigableKeySet());
        System.out.println("map.descendingKeySet() = " + map.descendingKeySet());

        System.out.println("map.headMap(4) = " + map.headMap(4, true));
        System.out.println("map.tailMap(3, false) = " + map.tailMap(3, false));
        System.out.println("map.subMap(3, true, 4, false) = " + map.subMap(3, true, 4, false));

    }
}
