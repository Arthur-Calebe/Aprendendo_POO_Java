package academy.devdojo.maratonajava.javacore.Rdates.test;

import java.util.Calendar;
import java.util.Date;

public class CalendarTest01 {
    public static void main(String[] args) {
        // a classe Calendar é abstrata, sendo assim, não pode ser instanciado com o new
        Calendar c = Calendar.getInstance();
        if (c.getFirstDayOfWeek() == Calendar.SUNDAY){
            System.out.println("O primeiro dia da semana é o domingo!!");
        }
        Date date = c.getTime();
        System.out.println(date);

        // com base na classe Calendar e usando a classe Date você consegue imprimir a data de hoje já que não sabemos formatar data

    }
}
