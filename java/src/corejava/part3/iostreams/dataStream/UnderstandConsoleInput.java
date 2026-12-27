package corejava.part3.iostreams.dataStream;

import java.io.Console;

public class UnderstandConsoleInput {

    static void main(String[] args) {
        Console c = System.console();

        if (c != null) {
            String s = c.readLine();
            System.out.println(s);
        }
    }
}
