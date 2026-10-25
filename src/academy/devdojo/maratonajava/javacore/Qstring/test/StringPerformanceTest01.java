package academy.devdojo.maratonajava.javacore.Qstring.test;

public class StringPerformanceTest01 {
    public static void main(String[] args) {

        long inicio = System.currentTimeMillis();
        concatSting(1000);
        long fim = System.currentTimeMillis();
        System.out.println("Tempo gasto = " + (fim - inicio) + "ms");
    }

        private static void concatSting(int tamanho){
        String texto = "";
            for (int i = 0; i < tamanho; i++) {
                texto +=i;
            }
        }
}

