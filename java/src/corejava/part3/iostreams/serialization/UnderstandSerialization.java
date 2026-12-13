package corejava.part3.iostreams.serialization;

import java.io.*;

public class UnderstandSerialization {

    static void main(String[] args) throws IOException, ClassNotFoundException {

        Student s1 = new Student(20, "Aquib");

        System.out.println("Serialization Started!!!");

        FileOutputStream fos = new FileOutputStream("D:\\streams\\serial.ser");

        ObjectOutputStream oos = new ObjectOutputStream(fos);

        oos.writeObject(s1);

        System.out.println("Serialization Ended");


        System.out.println("Deserialization Started!!!");

        FileInputStream fis = new FileInputStream("D:\\streams\\serial.ser");
        ObjectInputStream ois = new ObjectInputStream(fis);

        Student dser = (Student) ois.readObject();

        System.out.println("Deserialization Ended");

        System.out.println("Original : " + s1);
        System.out.println("Deserialized : " + dser);

        oos.close();
        ois.close();
    }
}


class Student implements Serializable {
    int id;
    String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "id : " + id + "\nname : " + name;
    }
}