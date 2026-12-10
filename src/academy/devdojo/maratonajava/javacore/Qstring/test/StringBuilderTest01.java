package academy.devdojo.maratonajava.javacore.Qstring.test;

public class StringBuilderTest01 {
    public static void main(String[] args) {
        String nome = "Arthur Calebe";
        nome.concat(" Carvalho Da Silva");
        System.out.println(nome);
        StringBuilder sb = new StringBuilder("Arthur Calebe");

        sb.append(" Carvalho Da Silva");
        // Nas Strings Builder o append funciona meio que como um concat
        System.out.println(sb);

        sb.reverse();
        // Inverte a ordem do texto
        System.out.println(sb);
    }
}
