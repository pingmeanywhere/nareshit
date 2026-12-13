package corejava.part3.iostreams.serialization;

import java.io.*;

public class MySerializable {

    static void main(String[] args) throws IOException, ClassNotFoundException {

        Cow d1 = new Cow();

        File file = new File("D:\\streams\\cow.ser");
        FileOutputStream fos = new FileOutputStream(file);
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(d1);
        oos.close();


        FileInputStream fis = new FileInputStream(file);
        ObjectInputStream ois = new ObjectInputStream(fis);
        Cow dog = (Cow) ois.readObject();

    }
}

class Cow implements Serializable {
    int i = 5;
    int j = 10;
}
