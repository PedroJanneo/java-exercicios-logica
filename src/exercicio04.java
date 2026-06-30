import java.util.Scanner;

public class exercicio04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um numero: ");
        int numero = scanner.nextInt();

        System.out.println("Antecessor de " + numero + " é " + (numero - 1));
        System.out.println("Sucessor de " + numero + " é " + (numero + 1));

        scanner.close();
    }
}
