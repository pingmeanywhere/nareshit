package corejava.part3.streamapi.lab1;

import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class GeneratePassword {

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int size = Integer.parseInt(sc.nextLine().strip());
        String user = sc.nextLine().strip();

        String result = Stream.of(user).map(val -> val.toLowerCase() + "_" + val.length() + "_#")
                .collect(Collectors.joining());

        System.out.println(result);

    }
}
