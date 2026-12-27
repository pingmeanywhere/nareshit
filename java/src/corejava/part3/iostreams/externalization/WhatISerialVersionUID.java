package corejava.part3.iostreams.externalization;

import java.io.*;

public class WhatISerialVersionUID {

    static void main(String[] args) throws IOException, ClassNotFoundException {

//        // Using Version 1 Dog
//        Dog dog = new Dog();
//
//        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("D:\\streams\\serialuid.ser"));
//        oos.writeObject(dog);


        // Deserialization

        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("D:\\streams\\serialuid.ser"));

        // Using Version 2 Dog
        Dog dserDog = (Dog) ois.readObject();
        System.out.println(dserDog.name);

    }
}

//// Version 1 Dog
//class Dog implements Serializable {
//    private static final long serialVersionUID = 1L;
//    String name = "Bucky";
//}

// Version 2 Dog
class Dog implements Serializable {
    private static final long serialVersionUID = 1L;
    String name = "Bucky";
    int age = 20;
}



