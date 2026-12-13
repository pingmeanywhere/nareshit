package corejava.part3.iostreams.serialization;

import java.io.*;

public class MultipleSerializationDemo {

    static void main(String[] args) throws IOException, ClassNotFoundException {

        Dog dog = new Dog();
        Cat cat = new Cat();

        System.out.println("Serialization Started!!!");
        FileOutputStream fos = new FileOutputStream("D:\\streams\\mulipleser.ser");
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(dog);
        oos.writeObject(cat);
        System.out.println("Serialization Ended");

        System.out.println("DeSerialization Started!!!");

        FileInputStream fis = new FileInputStream("D:\\streams\\mulipleser.ser");

        ObjectInputStream ois = new ObjectInputStream(fis);

        Dog dserDog = (Dog) ois.readObject();
        Cat dserCat = (Cat) ois.readObject();

        System.out.println("Before Serialization : ");
        System.out.println(dog);
        System.out.println(cat);

        System.out.println("After Serialization : ");
        System.out.println(dserDog);
        System.out.println(dserCat);

        System.out.println("DeSerialization Ended");

        oos.close();
        ois.close();

    }
}

class Dog implements Serializable {
    int i = 10;
    int j = 20;

    @Override
    public String toString() {
        return "i : " + i + "\nj : " + j;
    }
}

class Cat implements Serializable {
    int i = 30;
    int j = 40;

    @Override
    public String toString() {
        return "i : " + i + "\nj : " + j;
    }
}

