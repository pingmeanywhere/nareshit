package corejava.part3.iostreams.serialization;

import java.io.*;

public class MyFileWriteWithAppend {

    static void main(String[] args) throws IOException {


        FileWriter fw = new FileWriter("D:\\streams\\streams.txt", true);
//        char[] chars = {'H', 'E', 'L', 'L', 'O'};
//        fw.write(chars);
//        fw.append("\nHow are you");


        FileReader fr = new FileReader("D:\\streams\\streams.txt");
//        int ch;
//        while ((ch = fr.read()) != -1) {
//            System.out.print((char) ch);
//        }


        // Working with buffer

        try (BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write("From buffer writer");
        } catch (IOException _) {

        }

        try (BufferedReader br = new BufferedReader(fr)) {
            String s;
            while ((s = br.readLine()) != null) {
                System.out.println(s);
            }
        } catch (IOException _) {
        }


    }
}
