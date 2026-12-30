package corejava.part3.collections.map.identityHashmap;

import java.util.HashMap;
import java.util.IdentityHashMap;

public class UnderstandIdentityHashmap {

    static void main(String[] args) {
        HashMap<String, Integer> hashMap = new HashMap<>();
        String s1 = new String("key");
        String s2 = new String("key");

        hashMap.put(s1, 10);
        hashMap.put(s2, 20);

        System.out.println("hashMap = " + hashMap);    // {key=20}


        IdentityHashMap<String, Integer> identityHashMap = new IdentityHashMap<>();
        identityHashMap.put(s1, 10);
        identityHashMap.put(s2, 20);

        System.out.println("identityHashMap = " + identityHashMap);     // {key=20, key=10}
    }
}
