package corejava.part3.iostreams.characterStreams;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class WorkingOfFileReader {

    static void main(String[] args) {
        try {
            File file = new File("D:\\streams\\newfile.txt");
            FileReader fr = new FileReader(file);

//            System.out.println((char) fr.read()); // One character only
//            int ch;
//            while ((ch = fr.read()) != -1) {
//                System.out.print((char) ch);
//            }
            // Create a char [] array of size of the file
            char[] ch = new char[(int) file.length()];
            fr.read(ch);

            for (char c : ch) {
                System.out.print( c);
            }

            fr.close();


        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
