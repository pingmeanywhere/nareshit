package corejava.part3.collections.map.treemap;

import java.util.TreeMap;

public class ExploreTreeMap {

    static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(1, "One");
        map.put(2, "Two");
        map.put(3, "Three");
        map.put(4, "Four");
        map.put(5, "Five");
        map.put(6, "Six");
        map.put(7, "Seven");

        System.out.println("map = " + map);

        System.out.println("map.get(2) = " + map.get(2));
        System.out.println("map.firstKey() = " + map.firstKey());
        System.out.println("map.lastKey() = " + map.lastKey());

        System.out.println("map.floorKey(4) = " + map.floorKey(4));
        System.out.println("map.ceilingKey(5) = " + map.ceilingKey(5));
        System.out.println("map.lowerKey(3) = " + map.lowerKey(3));
        System.out.println("map.higherKey(4) = " + map.higherKey(4));

        System.out.println("map.headMap(4, true) = " + map.headMap(4, true));
        System.out.println("map.tailMap(5, false) = " + map.tailMap(5, false));
        System.out.println("map.subMap(1, false, 4, true) = " + map.subMap(1, false, 4, true));

        System.out.println("map.pollFirstEntry() = " + map.pollFirstEntry());
        System.out.println("map.pollLastEntry() = " + map.pollLastEntry());

        System.out.println("Current Map = " + map);

        System.out.println("map.descendingMap() = " + map.descendingMap());
        System.out.println("map.descendingKeySet() = " + map.descendingKeySet());

        System.out.println("map.entrySet() = " + map.entrySet());
        System.out.println("map.keySet() = " + map.keySet());
        System.out.println("map.values() = " + map.values());
        System.out.println("map.isEmpty() = " + map.isEmpty());

        System.out.println("map.comparator() = " + map.comparator());

    }
}
