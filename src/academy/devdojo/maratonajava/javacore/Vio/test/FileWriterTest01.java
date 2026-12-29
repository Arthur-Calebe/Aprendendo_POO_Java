package academy.devdojo.maratonajava.javacore.Vio.test;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileWriterTest01 {
    public static void main(String[] args) {
        File file02 = new File("File02.txt");
        try (FileWriter fw = new FileWriter(file02, true);) {
            // adicionando com o .write sempre que você rodar esse comando o texto no arquivo será "apagado" e escrito novamente
            // para adicionar um novo texto você tem que adicionar o boolean append com o , true
            fw.write("\nEssa é a segunda linha do arquivo\n Cauê Calebe");
            fw.flush();
            //serve para forçar a gravação imediata de todos os dados que estão temporariamente na memória (no buffer) para o arquivo no disco

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
