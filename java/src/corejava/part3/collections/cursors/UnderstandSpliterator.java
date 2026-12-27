package corejava.part3.collections.cursors;

import java.util.Arrays;
import java.util.List;
import java.util.Spliterator;

public class UnderstandSpliterator {

    static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 3, 5, 7, 9, 11, 14, 20);

        Spliterator<Integer> sp1 = list.spliterator();

        // sp1.tryAdvance(System.out::println); // 1 Consumed
        // sp1.forEachRemaining(System.out::println); // Start from 3

        Spliterator<Integer> sp2 = sp1.trySplit();

        sp1.forEachRemaining(System.out::println); // [9, 11, 14, 20]
        sp2.forEachRemaining(System.out::println); // [1, 3, 5, 7,]

    }
}
