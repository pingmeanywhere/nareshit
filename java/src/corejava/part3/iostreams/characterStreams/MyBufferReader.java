package corejava.part3.iostreams.characterStreams;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class MyBufferReader {

    static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("D:\\streams\\sample.txt"));
        BufferedReader brs = new BufferedReader(new FileReader("D:\\streams\\sample.txt"), 20);
    }
}
