package corejava.part3.iostreams.characterStreams;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class MyBWExample {

    static void main(String[] args) throws IOException {

        FileWriter fw = new FileWriter("D:\\streams\\sample.txt");
        BufferedWriter bw = new BufferedWriter(fw);

        bw.write("Hello Java");
        bw.close();
    }
}
