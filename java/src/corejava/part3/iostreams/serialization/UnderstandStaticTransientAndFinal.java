package corejava.part3.iostreams.serialization;

import java.io.*;

public class UnderstandStaticTransientAndFinal {

    static void main(String[] args) throws IOException, ClassNotFoundException {

        Member account = new Member();

        FileOutputStream fos = new FileOutputStream("D:\\streams\\account.ser");
        ObjectOutputStream oos = new ObjectOutputStream(fos);

        oos.writeObject(account);

        FileInputStream fis = new FileInputStream("D:\\streams\\account.ser");
        ObjectInputStream ois = new ObjectInputStream(fis);

        Member dserMember = (Member) ois.readObject();

        System.out.println(account + "------------->" + dserMember);
        oos.close();
        ois.close();
    }
}

class Member implements Serializable {
    static transient String name = "Aquib";
    final transient int age = 23;

    @Override
    public String toString() {
        return name + " : " + age;
    }
}