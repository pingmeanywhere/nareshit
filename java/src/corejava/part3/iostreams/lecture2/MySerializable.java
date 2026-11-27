package corejava.part3.iostreams.lecture2;

import java.io.*;

public class MySerializable {

    static void main(String[] args) throws IOException, ClassNotFoundException {

        Dog d1 = new Dog();

        File file = new File("D:\\streams\\dog.ser");
        FileOutputStream fos = new FileOutputStream(file);
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(d1);
        oos.close();


        FileInputStream fis = new FileInputStream(file);
        ObjectInputStream ois = new ObjectInputStream(fis);
        Dog dog = (Dog) ois.readObject();

    }
}

class Dog implements Serializable {
    int i = 5;
    int j = 10;
}
