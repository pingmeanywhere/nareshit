package corejava.part3.collections.map.hashmap;

import java.util.*;

public class ExploreHashMap {

    static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Asim");
        map.put(2, "Zara");
        map.put(3, "Nico");


        Set<Integer> keys = map.keySet();
        System.out.println(keys);

        Collection<String> values = map.values();
        System.out.println(values);

        Set<Map.Entry<Integer, String>> set = map.entrySet();

        Iterator<Map.Entry<Integer, String>> itr = set.iterator();

        while (itr.hasNext()) {
            Map.Entry<Integer, String> item = itr.next();
            System.out.println(item.getKey() + " : " + item.getValue());
        }
    }
}
