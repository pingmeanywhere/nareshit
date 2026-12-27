package corejava.part3.iostreams.dataStream;

import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class UnderstandDataOutputStream {

    static void main(String[] args) throws IOException {
        FileOutputStream fos = new FileOutputStream("D:\\streams\\datastream.txt");
        DataOutputStream dos = new DataOutputStream(fos);

        dos.writeInt(101);
        dos.writeDouble(3.56);
        dos.writeChar('H');
        dos.writeBoolean(true);
        dos.writeUTF("HELLO WHO ARE YOU");
        dos.close();

        System.out.println("Data Written");
    }
}
