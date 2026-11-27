package corejava.part3.streamapi.lab1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ItemDiscountProcessing {

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int size = Integer.parseInt(sc.nextLine().strip());

        List<Item> list = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            list.add(new Item(sc.nextLine(), Integer.parseInt(sc.nextLine().strip())));
        }


        list.stream().peek(item -> System.out.println("Original Price: " + item))
                .map(item -> new Item(item.getName(), item.getPrice() * 0.9))
                .forEach(item -> System.out.println("Final Price: " + item));
    }
}

class Item {
    private String name;
    private double price;


    public Item(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return name + " " + price;
    }
}
