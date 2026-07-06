import java.util.Random;

public class exercicio21 {
    public static void main(String[] args) {
        Random geradorAleatorio = new Random();

        int numero = geradorAleatorio.nextInt(101);
        System.out.println(numero);
    }
}
