package academy.devdojo.maratonajava.javacore.Vio.test;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FileReaderTest01 {
    public static void main(String[] args) {
        try (FileReader fr = new FileReader("File02.txt")){;
//            char[] in = new char[52];
//            fr.read(in);
//            for (char c : in) {
//                System.out.print(c);
//            }
            // lendo cada letra escrita por meio da sua posição e imprimindo até que não tenha mais nenhuma
            int i;
            while ((i = fr.read()) != -1){
                System.out.println((char) i);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
