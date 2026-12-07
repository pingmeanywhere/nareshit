package corejava.part3.whynot;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

public class IntroductionToReflectionApi {

    static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, InstantiationException, IllegalAccessException, InvocationTargetException {

        Student student = new Student("Aquib", 101);

//        Class<?> studentClass = Class.forName("corejava.part3.whynot.Student");
//        System.out.println(Student.class);

//        System.out.println(Arrays.toString(studentClass.getDeclaredFields()));
//        Class<?> studentClass = student.getClass();
//        Class<?> studentClass = Student.class;
    }
}


class Student {
    private String name;
    private final int rollNumber;

    public Student(String name, int rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
    }

    public String getName() {
        return name;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public String toString() {
        return "Name : " + name + "\nRoll : " + rollNumber;
    }

    private void display() {
        System.out.println(this);
    }
}