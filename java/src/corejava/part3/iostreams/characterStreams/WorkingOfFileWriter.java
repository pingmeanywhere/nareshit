package corejava.part3.iostreams.characterStreams;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class WorkingOfFileWriter {

    static void main(String[] args) {

        try {
            File file = new File("D:\\streams\\newfile.txt");
            // Append mode is true
            FileWriter fw = new FileWriter(file, true);


            fw.write("Hello how are you buddy.");

            // For new line
            fw.write("\nIn the new line");

            fw.write(65); // casted to 'A'

            // writing chars array
            char[] chars = {'N', 'O'};
            fw.write(chars);

            fw.flush();
            fw.close();


        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }
}
