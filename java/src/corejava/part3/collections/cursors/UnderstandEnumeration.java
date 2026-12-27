package corejava.part3.collections.cursors;

import java.util.Enumeration;
import java.util.List;
import java.util.Vector;

public class UnderstandEnumeration {

    static void main(String[] args) {
        Vector<Integer> vector = new Vector<>(List.of(1, 2, 3, 4, 5, 6));
        Enumeration<Integer> ie = vector.elements();

        while (ie.hasMoreElements()) {
            Integer current = ie.nextElement();
            System.out.println("Element : " + current);
        }
    }
}
