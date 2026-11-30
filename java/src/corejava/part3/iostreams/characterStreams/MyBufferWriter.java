package corejava.part3.iostreams.characterStreams;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class MyBufferWriter {

    static void main(String[] args) throws IOException {
//        BufferedWriter bw = new BufferedWriter(new FileWriter("D:\\streams\\newfile.txt"));
        BufferedWriter bwt = new BufferedWriter(new BufferedWriter(new FileWriter("D:\\streams\\newfile.txt")));
    }
}
