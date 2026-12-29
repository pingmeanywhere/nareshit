package corejava.part3.collections.map.linkedhashmap;

import java.util.LinkedHashMap;

public class WhatIsLinkedHashMap {

    static void main(String[] args) {
        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();
        map.put(3, "Third");
        map.put(4, "Fourth");
        map.put(5, "Fifth");

        System.out.println("map = " + map);
        map.put(4, "FOURTH");

        System.out.println("After update : map = " + map);

        System.out.println("map.get(1) = " + map.get(1));

        System.out.println("map.containsValue(\"Third\") = " + map.containsValue("Third"));
        System.out.println("map.containsKey(5) = " + map.containsKey(5));

        System.out.println("map.remove(4) = " + map.remove(4));
        System.out.println("map = " + map);

        System.out.println("map.size() = " + map.size());
        System.out.println("map.isEmpty() = " + map.isEmpty());

        System.out.println("map.keySet() = " + map.keySet());
        System.out.println("map.values() = " + map.values());

        map.clear();

        System.out.println("map.isEmpty() = " + map.isEmpty());

    }
}
