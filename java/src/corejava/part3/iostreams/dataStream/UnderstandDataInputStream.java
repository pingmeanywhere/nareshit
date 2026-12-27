package corejava.part3.iostreams.dataStream;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;

public class UnderstandDataInputStream {

    static void main(String[] args) throws IOException {
        FileInputStream fis = new FileInputStream("D:\\streams\\datastream.txt");
        DataInputStream dis = new DataInputStream(fis);

        System.out.println(dis.readInt());
        System.out.println(dis.readDouble());
        System.out.println(dis.readChar());
        System.out.println(dis.readBoolean());
        System.out.println(dis.readUTF());

        dis.close();

    }
}
