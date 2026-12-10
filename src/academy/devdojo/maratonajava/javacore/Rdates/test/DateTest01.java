package academy.devdojo.maratonajava.javacore.Rdates.test;

import java.util.Date;

public class DateTest01 {
    public static void main(String[] args) {
        // não é tão utilizado em sistemas modernos
        Date date = new Date(1000000000); // trabalha com Long
        System.out.println(date);

        // conta o tempo a partir de milisegundos
    }
}
