package corejava.part3.iostreams.characterStreams;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class AllBufferReaderMethods {

    static void main(String[] args) throws IOException {
        BufferedReader br =
                new BufferedReader(new FileReader("D:\\streams\\sample.txt"));

        char ch = (char) br.read(); // A

        char[] chars = new char[5];
        br.read(chars); // stores the character into the chars

        String s;
        while ((s = br.readLine()) != null) {
            System.out.println(s);
        }

        br.close();
    }
}
