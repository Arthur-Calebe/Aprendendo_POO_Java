package academy.devdojo.maratonajava.javacore.Vio.test;

import java.io.File;
import java.io.IOException;
import java.util.Date;

public class FileTest01 {
    public static void main(String[] args) {
        File file = new File("file.txt");
        try {
            // boolean delete = file.delete(); Método usado para deletar o arquivo criado
            boolean isCreated = file.createNewFile();
            System.out.println(isCreated);

            System.out.println("path: " + file.getPath());
            System.out.println("path absoluta: " + file.getAbsolutePath());
            // método utilizado para saber a "localização" do arquivo

            System.out.println("is file: " + file.isFile());
            System.out.println("is directory: " + file.isDirectory());
            // métodos para saber "informações" do arquivo

            System.out.println("Last modified: " + new Date(file.lastModified()));
            // método para achar a sua ultima modificação

            boolean exists = file.exists();
            if (exists == true){
                System.out.println("Arquivo já existente");
            }else {
                System.out.println("Arquivo não encontrado");
            }
            // método exists funciona para saber se o arquivo já existe

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
