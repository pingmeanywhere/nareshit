package corejava.part3.streamapi.lab1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DynamicSalary {

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int size = Integer.parseInt(sc.nextLine().strip());

        List<Double> list = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            list.add(Double.parseDouble(sc.nextLine().strip()));
        }

        list.stream().map(val -> val < 50000 ? val * 1.2 : val * 1.1)
                .forEach(val -> System.out.println(Math.round(val * 10.0) / 10.0 + " "));


    }
}
