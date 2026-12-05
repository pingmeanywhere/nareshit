package corejava.part3.collections.arraylist;

import java.util.ArrayList;
import java.util.List;

public class IntroductionToArrayList {

    static void main(String[] args) {
//        List<Integer> list = List.of(1, 2, 3, 4, 5, 6);
//        list.add(10);
//        List<Integer> clist = List.copyOf(list);
//        clist.add(10);

//        List<Integer> list = new ArrayList<>(List.of(1, 2, 3, 4));
//        list.add(20); // ⇒  [1, 2, 3, 4, 20]


//        List<Integer> list = new ArrayList<>(List.of(1, 2, 3, 4));
//        System.out.println(list.remove(2)); // ⇒ Removes 2nd index element : 3
//        System.out.println(list.remove(Integer.valueOf(2))); // ⇒ Removes value 2
//        System.out.println(list); // [1, 4]

//        List<Integer> list = new ArrayList<>(List.of(1, 2, 3, 4));
//        System.out.println(list.size()); // ⇒ 4
//        System.out.println(list.isEmpty()); // ⇒ false
//        list.clear();                       // Removes all the element from the list
//        System.out.println(list.size());    // ⇒ 0
//        System.out.println(list.isEmpty()); // ⇒ true

//        List<Integer> list = new ArrayList<>(List.of(1, 2, 3, 4));
//        list.add(20);
//        // ⇒ 20 added at the last : [1, 2, 3, 4, 20]
//        list.add(0, 19);
//        // ⇒ 19 added at the 0th index : [19, 1, 2, 3, 4, 20]
//        list.addAll(List.of(0, 0, 0));
//        // ⇒ all elements added at the last : [19, 1, 2, 3, 4, 20, 0, 0, 0]
//        list.addAll(1, List.of(6, 6, 6));
//        // ⇒ all elements added at the 1st index : [19, 6, 6, 6, 1, 2, 3, 4, 20, 0, 0, 0]


        List<Integer> list = new ArrayList<>(List.of(1, 2, 3, 4));
        System.out.println(list.get(0));    // ⇒ 1
        list.set(0, 7);                     // ⇒ Replaces 1 with 7
        System.out.println(list);           // [7, 2, 3, 4]
    }
}
