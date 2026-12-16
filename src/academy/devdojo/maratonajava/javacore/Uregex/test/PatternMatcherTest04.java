package academy.devdojo.maratonajava.javacore.Uregex.test;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PatternMatcherTest04 {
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

        String regex = "0[xX]([0-9a-fA-F])+(\\s|$)";
        // [a-z A-F] <- de a até z minúsculo e de A a F maiúsculo
        String texto = "12 0x 0X 0xFFABC 0x10G 0x1";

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
