package corejava.part3.iostreams.serialization;

import java.io.*;

public class CustomizedSerialization {

    static void main(String[] args) throws IOException, ClassNotFoundException {

        User user = new User();
        System.out.println(user.email + " -------> " + user.password);

        FileOutputStream fos = new FileOutputStream("D:\\streams\\custom-serialize.ser");
        ObjectOutputStream oos = new ObjectOutputStream(fos);

        oos.writeObject(user);


        FileInputStream fis = new FileInputStream("D:\\streams\\custom-serialize.ser");
        ObjectInputStream ois = new ObjectInputStream(fis);

        User dserUser = (User) ois.readObject();
        oos.close();
        ois.close();

        System.out.println(dserUser.email + " -------> " + dserUser.password);

    }
}

class User implements Serializable {
    String email = "aquib@gmail.com";
    transient String password = "aquib123";

    @Serial
    private void writeObject(ObjectOutputStream oos) throws IOException {
        oos.defaultWriteObject();

        String encryptedPassword = "ENC_" + password;
        oos.writeObject(encryptedPassword);
    }

    @Serial
    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        ois.defaultReadObject();

        String encryptedPassword = (String) ois.readObject();
        password = encryptedPassword.replace("ENC_", "");
    }
}
