package corejava.part3.collections.generics;

public class IntroductionToGenerics {

    static void main(String[] args) {
        BetterPrint<Integer> bp = new BetterPrint<>();
        bp.print(100);
    }
}

class BetterPrint<T> {
    void print(T data) {
        System.out.println(data);
    }
}
