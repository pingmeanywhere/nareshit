package corejava.part3.collections.map.weakHashmap;

import java.util.HashMap;
import java.util.WeakHashMap;

public class ExamplesOfWeakHashmap {

    static void main(String[] args) throws InterruptedException {
        HashMap<String, Integer> hashMap = new HashMap<>();
        WeakHashMap<String, Integer> weakHashMap = new WeakHashMap<>();

        String strongKey = new String("StrongKey");
        String weakKey = new String("WeakKey");

        hashMap.put(strongKey, 10);
        hashMap.put(weakKey, 20);

        weakHashMap.put(strongKey, 40);
        weakHashMap.put(weakKey, 50);

        weakKey = null;
        strongKey = null;

        System.gc();
        Thread.sleep(5000);

        System.out.println("hashMap = " + hashMap);
        System.out.println("weakHashMap = " + weakHashMap);

    }
}
