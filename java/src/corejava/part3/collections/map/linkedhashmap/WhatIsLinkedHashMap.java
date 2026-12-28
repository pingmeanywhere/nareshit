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

        System.out.println("map = " + map);

        System.out.println("map.get(1) = " + map.get(1));

        System.out.println("map = " + map);

    }
}
