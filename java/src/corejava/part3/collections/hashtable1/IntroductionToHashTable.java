package corejava.part3.collections.hashtable1;

import java.util.Hashtable;

public class IntroductionToHashTable {

    static void main(String[] args) {
        Hashtable<Integer, String> table = new Hashtable<>();
//        System.out.println(table.put(1, 20));
//        System.out.println(table.put(1, 23));

//        System.out.println(table.remove(1));
        System.out.println(table.putIfAbsent(1, "hello"));
        System.out.println(table.putIfAbsent(1, null));
        System.out.println(table);

    }
}
