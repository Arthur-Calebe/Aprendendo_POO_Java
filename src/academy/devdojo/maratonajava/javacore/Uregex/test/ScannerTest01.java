package academy.devdojo.maratonajava.javacore.Uregex.test;

public class ScannerTest01 {
    public static void main(String[] args) {
        String texto = "Arthur, Cauê, Angélica";
        String[] nomes = texto.split(","); // dentro do split você diz aonde deve ser "cortado" o texto

        for (String nome : nomes) {
            System.out.println("Tokens: " + nome.trim());

        } // Aqui após cada pedaço do texto for separado ele é visualizado via um sout

    }
}
