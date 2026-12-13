package corejava.part3.iostreams.serialization;

import java.io.*;

public class UnderstandObjectGraphSerialization {

    static void main(String[] args) throws IOException, ClassNotFoundException {

        Engine engine = new Engine();

        System.out.println("Serialization Started");

        FileOutputStream fos = new FileOutputStream("D:\\streams\\thar-engine.ser");
        ObjectOutputStream oos = new ObjectOutputStream(fos);

        oos.writeObject(engine);

        System.out.println("Serialization Ended");


        System.out.println("Deserialization Started");

        FileInputStream fis = new FileInputStream("D:\\streams\\thar-engine.ser");
        ObjectInputStream ois = new ObjectInputStream(fis);

        Engine dserEngine = (Engine) ois.readObject();

        System.out.println("Deserialization Ended");

        System.out.println(engine.car.thar.name + " -----------------> " + dserEngine.car.thar.name);

    }
}


class Thar implements Serializable {
    String name = "Thar";
}

class Car implements Serializable {
    Thar thar = new Thar();
}


class Engine implements Serializable {
    Car car = new Car();
}