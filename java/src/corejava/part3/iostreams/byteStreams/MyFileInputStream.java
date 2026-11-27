package corejava.part3.iostreams.byteStreams;

import java.io.FileInputStream;
import java.io.IOException;

public class MyFileInputStream {

    static void main(String[] args) throws IOException {

        // Create a file object

//        File file = new File("D:\\streams\\streams.txt");
//        FileInputStream fis = new FileInputStream(file);

        FileInputStream fis = new FileInputStream("D:\\streams\\streams.txt");
        int ch;
        while ((ch = fis.read()) != -1) {
            // Taking one byte at a time and casting that byte to char then printing
            System.out.print((char) ch);
        }
        fis.close();
    }
}
