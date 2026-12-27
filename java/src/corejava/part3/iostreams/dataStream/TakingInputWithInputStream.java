package corejava.part3.iostreams.dataStream;

import java.io.IOException;

public class TakingInputWithInputStream {

    static void main(String[] args) throws IOException {
        int value = System.in.read();
        System.out.println(value);
    }
}
