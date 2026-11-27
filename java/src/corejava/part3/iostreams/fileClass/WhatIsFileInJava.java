package corejava.part3.iostreams.fileClass;

import java.io.File;
import java.io.IOException;

public class WhatIsFileInJava {

    static void main(String[] args) throws IOException {

//        File file = new File("D:\\streams\\sample.txt");
//        System.out.println(file.exists()); // false
//        file.createNewFile();
//        System.out.println(file.exists()); // true

        File file = new File("D:\\streams\\folder");
        System.out.println(file.exists()); // false
        file.mkdir();
        System.out.println(file.exists()); // true
    }
}
