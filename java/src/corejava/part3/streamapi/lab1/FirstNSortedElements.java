package corejava.part3.streamapi.lab1;

import java.util.ArrayList;
import java.util.Scanner;

public class FirstNSortedElements {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int size = Integer.parseInt(sc.nextLine().strip());

        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            list.add(Integer.parseInt(sc.nextLine().strip()));
        }
        int n = Integer.parseInt(sc.nextLine().strip());

        list.stream().sorted().limit(n).forEach(System.out::println);


    }
}
