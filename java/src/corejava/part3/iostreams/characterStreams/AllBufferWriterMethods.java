package corejava.part3.iostreams.characterStreams;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class AllBufferWriterMethods {
    static void main(String[] args) throws IOException {

        BufferedWriter bw = new BufferedWriter(
                new FileWriter("D:\\streams\\sample.txt", true));

        bw.write(65);
        bw.write(new char[]{'h', 'e', 'l', 'l', 'o'});
        bw.write("Hello How are you");

        bw.flush();
        bw.newLine();
        bw.write("Writing after the new line");
        bw.close();
    }
}
