package corejava.part3.iostreams.dataStream;

import java.io.DataInputStream;
import java.io.IOException;

public class TakeInputWithDataInput {

    static void main(String[] args) throws IOException {
        DataInputStream dis = new DataInputStream(System.in);

        String name = dis.readLine();
        System.out.println(name);
    }
}

