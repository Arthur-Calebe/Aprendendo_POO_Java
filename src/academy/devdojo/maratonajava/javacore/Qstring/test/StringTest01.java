package academy.devdojo.maratonajava.javacore.Qstring.test;

public class StringTest01 {
    public static void main(String[] args) {
        String nome = "Arthur"; // String vai para a constant pool
        String nome2 = "Arthur";

        nome = nome.concat(" Calebe");
        System.out.println(nome);
        System.out.println(nome == nome2);

        String nome3 = new String("Arthur");
        System.out.println(nome3);
        System.out.println(nome2 == nome3.intern());
    }
}
