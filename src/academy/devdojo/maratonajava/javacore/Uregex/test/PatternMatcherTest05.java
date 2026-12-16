package academy.devdojo.maratonajava.javacore.Uregex.test;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PatternMatcherTest05 {
    public static void main(String[] args) {
        // \\d = todos os dígitos
        // \\D = tudo o que NÃO for dígito
        // \\s = todos os espaços em branco \\t \\n \\f
        // \\S = todos os os caracteres excluindo os espaços
        // \\w = a-AZ-Z, digitos, _
        // [] = procurar o que está dentro um por vez.
        // ? Zero ou uma
        // * zero ou mais
        // + uma ou mais
        // {n, m} do "n" até o "m"
        // ()
        // |
        // $
        // . 1.3 = 123, 133, 1@3

        String regex = "([a-zA-Z0-9\\._-])+@([a-zA-Z])+(\\.([a-zA-Z])+)+";
        // [a-z A-F] <- de a até z minúsculo e de A a F maiúsculo
        String texto = "naruto@gmail.com, sasuke@gmail.com, sakura@mail, kakashi@gmail.com.br";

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
