package corejava.part3.iostreams.byteStreams;

import java.io.FileOutputStream;
import java.io.IOException;

public class MyFileOutputStream {

    static void main(String[] args) throws IOException {

//        File file = new File("D:\\streams\\streams.txt");
//        FileOutputStream fos = new FileOutputStream(file);

//        FileOutputStream fos = new FileOutputStream("D:\\streams\\streams.txt");

        FileOutputStream fos = new FileOutputStream("D:\\streams\\streams.txt", true);
        byte [] words = ("Writing this in byte file output stream").getBytes();
        fos.write(words);
        fos.close();

    }
}
