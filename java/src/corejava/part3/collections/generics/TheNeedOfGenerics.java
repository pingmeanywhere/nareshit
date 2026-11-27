package corejava.part3.collections.generics;

import java.util.ArrayList;

public class TheNeedOfGenerics {

    static void main(String[] args) {
//        ArrayList list = new ArrayList();
//        list.add("Hello");
//        list.add(10);
//        list.add(true);

        ArrayList<Integer> list = new ArrayList<>();
        list.add(10); // OK
//        list.add("hello"); // ERROR
    }
}
