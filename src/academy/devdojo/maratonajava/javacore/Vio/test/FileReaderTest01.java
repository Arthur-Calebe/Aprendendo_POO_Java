package academy.devdojo.maratonajava.javacore.Vio.test;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FileReaderTest01 {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("File02.txt");
            System.out.println(fr.read());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
