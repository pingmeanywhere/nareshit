package corejava.part3.iostreams.serialization;

import java.io.*;

public class MySerializableWRTInheritanceChild {

    static void main(String[] args) throws IOException, ClassNotFoundException {
        Son son = new Son();

        FileOutputStream fos = new FileOutputStream("D:\\streams\\inherited-child-serialize.ser");
        ObjectOutputStream oos = new ObjectOutputStream(fos);

        oos.writeObject(son);

        System.out.println("Deserialization Ended");
        FileInputStream fis = new FileInputStream("D:\\streams\\inherited-child-serialize.ser");
        ObjectInputStream ois = new ObjectInputStream(fis);

        Son dserSon = (Son) ois.readObject();

        System.out.println(dserSon.balance + " -----------> " + dserSon.marks);

        oos.close();
        ois.close();

    }
}


class Father {
    int balance = 60000;

    Father() {
        System.out.println("Father constructor called");
    }
}

class Son extends Father implements Serializable {
    int marks = 20;

    Son() {
        System.out.println("Son constructor called");
    }
}


