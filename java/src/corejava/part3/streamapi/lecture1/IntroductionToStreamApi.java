package corejava.part3.streamapi.lecture1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Stream;

public class IntroductionToStreamApi {

    static boolean isPrime(int num) {
        if (num < 2) {
            return false;
        }
        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }


    static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 1, 1, 10, 3, 6, 9, 11, 23, 34, 76, 49));

        Stream<Integer> stream = list.stream();
//        stream.filter(IntroductionToStreamApi::isPrime).forEach(System.out::println);
//        stream.map(item -> item * 10).forEach(System.out::println);

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> prices = new ArrayList<>();

//        for (int i = 0; i < 5; i++) {
//            prices.add(Integer.parseInt(sc.nextLine()));
//        }

        Stream<Integer> ps = prices.stream();

        // n - n * 0.2 = n (1 - 0.2) = n * 0.8

//        ps.map(item -> item - item * 0.2)
//                .filter(item -> item > 500).forEach(System.out::println);

//        long count = stream.filter(item -> item % 2 == 0).count();
//        System.out.println(count);

//        stream.sorted().forEach(System.out::println);
//        stream.sorted((o1, o2) -> o2 - o1).forEach(System.out::println);


        stream.distinct().forEach(System.out::println);

    }
}
