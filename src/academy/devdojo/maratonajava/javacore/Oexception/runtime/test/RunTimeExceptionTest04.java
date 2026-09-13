package academy.devdojo.maratonajava.javacore.Oexception.runtime.test;

public class RunTimeExceptionTest04 {
    public static void main(String[] args) {
        // exceções mais genéricas sempre tem que ir para o final

        try{
            throw new ArrayIndexOutOfBoundsException();
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Dentro do ArrayIndexOutOfBoundsException");
        }catch (IndexOutOfBoundsException e ){
            System.out.println("Dentro do IndexOutOfBoundsException");
        }
    }
}
