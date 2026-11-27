package corejava.part3.collections.generics;

public class TheTypesOfGenerics {

    static void main(String[] args) {
//        Calculate c = new Calculate();
//        c.sum("hello", true);
//        c.sum(34, 10.5);

    }
}

/// / generic class
//class  Box<T> {
//    T data;
//}


//class Calculate {
//    public <T, E> void sum(T a, E b) {
//        System.out.println("values  : " + a + " , " + b);
//    }
//}

interface Student<T> {
    void getMarks(T rollNumber);
}
