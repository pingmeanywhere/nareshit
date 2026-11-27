package corejava.part3.streamapi.lab1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FirstNNumbers {

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int size = Integer.parseInt(sc.nextLine().strip());

        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            list.add(Integer.parseInt(sc.nextLine().strip()));
        }
        int n = Integer.parseInt(sc.nextLine().strip());

        List<Integer> res = list.stream().filter(val -> val > 50).limit(n).toList();

        res.forEach(System.out::println);
    }
}
