package corejava.part3.collections.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MySynchronizedArrayList {


    static void main(String[] args) {

        ArrayList<String> al = new ArrayList<>();
        al.add("A");
        al.add("B");
        al.add("C");

        List<String> list = Collections.synchronizedList(al);

        // Thread 1: Iteration
        Thread t1 = new Thread(() -> {
            synchronized (list) {
                for (String s : list) {
                    System.out.println(s);
                }
            }
        });

        // Thread 2: Modification
        Thread t2 = new Thread(() -> {
            list.add("D");
            System.out.println("D added");
        });

        t1.start();
        t2.start();
    }
}
