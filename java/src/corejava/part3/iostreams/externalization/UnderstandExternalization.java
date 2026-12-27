package corejava.part3.iostreams.externalization;

import java.io.*;

public class UnderstandExternalization {

    static void main(String[] args) throws IOException, ClassNotFoundException {

        Student student = new Student(101, "Aquib", 23);

        System.out.println("Before Externalization \n" + student);

        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("D:\\streams\\external.ser"));
        oos.writeObject(student);

        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("D:\\streams\\external.ser"));

        Student dserStudent = (Student) ois.readObject();
        System.out.println("After Externalization \n" + dserStudent);

        oos.close();
        ois.close();

    }

}

class Student implements Externalizable {

    int id;
    String name;
    int age;

    public Student() {
        System.out.println("No Argument Constructor Called\n");
    }

    public Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }


    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeInt(id);
        out.writeObject(name);
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        this.id = in.readInt();
        this.name = (String) in.readObject();
    }

    @Override
    public String toString() {
        return "Id : " + id
                + "\nName : " + name
                + "\nAge : " + age + "\n";
    }
}
