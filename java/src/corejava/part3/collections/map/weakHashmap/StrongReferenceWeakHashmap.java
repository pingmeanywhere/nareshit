package corejava.part3.collections.map.weakHashmap;

import java.util.WeakHashMap;

public class StrongReferenceWeakHashmap {

    static void main(String[] args) throws InterruptedException {
        WeakHashMap<String, Integer> map = new WeakHashMap<>();
        map.put(new String("key"), 10);

        System.gc();
        Thread.sleep(5000);

        System.out.println("map = " + map);         // Probably Output = {}
    }
}
