package corejava.part3.iostreams.characterStreams;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class AllPrintWriterMethods {

    static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter(
                new FileWriter("D:\\streams\\sample.txt"));

//        //Write
//        pw.write(65);       // A
//        pw.write("HELLO");  // Hello
////        pw.write(true);     // Wrong
////        pw.write(23.5);        // Wrong
//        pw.flush();

//        // print
//        pw.print(65);       // 65
//        pw.print("Hello");  // Hello
//        pw.print(23.6);     // 23.6
//        pw.print(true);     // true
//        pw.flush();

        // println
        pw.println(65);       // 65
        pw.println("Hello");  // Hello
        pw.println(23.6);     // 23.6
        pw.println(true);     // true
        pw.flush();
    }
}
