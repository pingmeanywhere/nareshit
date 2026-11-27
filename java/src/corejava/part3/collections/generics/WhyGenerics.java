package corejava.part3.collections.generics;

public class WhyGenerics {

    static void main(String[] args) {
        MyPrint mp = new MyPrint();
        mp.print("hello");
    }
}

class MyPrint {
    void print(String val) {
        System.out.println(val);
    }
}