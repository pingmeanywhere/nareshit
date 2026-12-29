package corejava.part3.collections.map.linkedhashmap;

import java.util.LinkedHashMap;

public class AccessOrderedLinkedHashmap {

    static void main(String[] args) {
        LinkedHashMap<Integer, String> map = new LinkedHashMap<>(16, 0.75f, true);
        map.put(1, "Hello");
        map.put(2, "How");
        map.put(3, "Why");

        System.out.println("map = " + map);                 // {1=Hello, 2=How, 3=Why}
        System.out.println("map.get(1) = " + map.get(1));
        System.out.println("map = " + map);                 // {2=How, 3=Why, 1=Hello}
    }
}
