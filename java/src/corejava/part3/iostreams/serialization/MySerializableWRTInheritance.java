package corejava.part3.iostreams.serialization;

import java.io.*;

public class MySerializableWRTInheritance {

    static void main(String[] args) throws IOException, ClassNotFoundException {

        Child child = new Child();
        System.out.println(" -----> " + child.work);

        FileOutputStream fos = new FileOutputStream("D:\\streams\\inherited-serialize.ser");
        ObjectOutputStream oos = new ObjectOutputStream(fos);

        oos.writeObject(child);

        FileInputStream fis = new FileInputStream("D:\\streams\\inherited-serialize.ser");
        ObjectInputStream ois = new ObjectInputStream(fis);

        Child dserChild = (Child) ois.readObject();

        System.out.println(dserChild.work + " -----> " + dserChild.school);

    }
}

class Parent implements Serializable {
    String work = "Employee";
}

class Child extends Parent {
    String school = "MKB School";
}
