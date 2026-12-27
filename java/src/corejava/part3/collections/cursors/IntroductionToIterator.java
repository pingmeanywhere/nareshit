package corejava.part3.collections.cursors;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class IntroductionToIterator {

    static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>(List.of(10, 20, 30, 40, 50));
        System.out.println(list);

        Iterator<Integer> it = list.iterator();

        while (it.hasNext()) {
            Integer current = it.next();
            if (current == 20) {
                it.remove();
            }
        }

        System.out.println(list);

        it.forEachRemaining(System.out::println);
    }
}
