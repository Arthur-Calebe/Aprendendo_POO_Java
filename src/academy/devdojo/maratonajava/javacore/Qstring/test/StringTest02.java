package academy.devdojo.maratonajava.javacore.Qstring.test;

public class StringTest02 {
    public static void main(String[] args) {
        String nome = "Naruto";
        String numeros = "12345";
        System.out.println(nome.charAt(1)); // com isso você consegue "capturar" uma letra pelo seu índice
        System.out.println(nome.length()); // método para descobrir o tamanho de uma palavra
        System.out.println(nome.replace("Na", "Bo")); // com isso você consegue trocar determinada parte da palavra ou texto
        System.out.println(nome.toLowerCase()); // transformar tudo em minusculo
        System.out.println(nome.toUpperCase()); // transformar tudo em maiusculo
        System.out.println(numeros.substring(0, 4)); // delimitando de qual a qual índice você quer que imprima
        System.out.println(nome.trim()); // remove os espaços em brancos no início e fim
    }
}
