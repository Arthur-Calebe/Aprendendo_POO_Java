package academy.devdojo.maratonajava.javacore.Uregex.test;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PatternMatcherTest02 {
    public static void main(String[] args) {
        // \\d = todos os dígitos
        // \\D = tudo o que NÃO for dígito
        // \\s = todos os espaços em branco \\t \\n \\f
        // \\S = todos os os caracteres excluindo os espaços
        // \\w = a-AZ-Z, digitos, _
        String regex = "\\W";
        String texto = "@#ad6_18s 43a2s 2";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(texto);

        System.out.println("Texto:  " + texto);
        System.out.println("Indice: 123456789");
        System.out.println("Regex: " + regex);
        System.out.println("Posições encontradas");

        while (matcher.find()){
            System.out.print(matcher.start() + " " + matcher.group() + "\n");
        }
    }
}
