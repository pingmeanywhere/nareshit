package corejava.part3.collections.cursors;

import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class UnderstandListIterator {

    static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>(List.of(1, 3, 6, 8, 11, 15, 18));

        ListIterator<Integer> itr = list.listIterator();

        while (itr.hasNext()) {
            Integer current = itr.next();

            if (current % 2 == 0) {
                itr.set(current / 2);
            }
        }
        while (itr.hasPrevious()) {
            System.out.print(itr.previous() + " ");
        }
    }
}
