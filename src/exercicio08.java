import java.util.Scanner;

public class exercicio08 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite 3 valores:");
        System.out.println("Valor 1: ");
        int numeroUm = scanner.nextInt();
        System.out.println("Valor 2: ");
        int numeroDois = scanner.nextInt();
        System.out.println("Valor 3: ");
        int numeroTres = scanner.nextInt();


        if (numeroUm > numeroDois && numeroDois > numeroTres) {
            System.out.println("A ordem é: " + numeroUm + ", " + numeroDois + ", " + numeroTres);
        } else if (numeroUm > numeroTres && numeroTres > numeroDois) {
            System.out.println("A ordem é: " + numeroUm + ", " + numeroTres + ", " + numeroDois);
        }
        else if (numeroDois > numeroUm && numeroUm > numeroTres) {
            System.out.println("A ordem é: " + numeroDois + ", " + numeroUm + ", " + numeroTres);
        } else if (numeroDois > numeroTres && numeroTres > numeroUm) {
            System.out.println("A ordem é: " + numeroDois + ", " + numeroTres + ", " + numeroUm);
        }
        else if (numeroTres > numeroUm && numeroUm > numeroDois) {
            System.out.println("A ordem é: " + numeroTres + ", " + numeroUm + ", " + numeroDois);
        } else if (numeroTres > numeroDois && numeroDois > numeroUm) {
            System.out.println("A ordem é: " + numeroTres + ", " + numeroDois + ", " + numeroUm);
        }

        scanner.close();
    }
}