package corejava.part3.collections.map.sortedMap;

import java.util.SortedMap;
import java.util.TreeMap;

public class LetsUnderstandSortedMap {

    static void main(String[] args) {
        SortedMap<Integer, String> map = new TreeMap<>();
        map.put(1, "Salt");
        map.put(2, "Water");
        map.put(3, "Sugar");
        map.put(4, "Tea");
        map.put(5, "Picle");

        System.out.println("map = " + map);

        System.out.println("map.comparator() = " + map.comparator());

        System.out.println("map.firstKey() = " + map.firstKey());
        System.out.println("map.lastKey() = " + map.lastKey());

        System.out.println("map.headMap(3) = " + map.headMap(3));
        System.out.println("map.tailMap(3) = " + map.tailMap(3));
        System.out.println("map.subMap(2, 4) = " + map.subMap(2, 4));
    }
}
