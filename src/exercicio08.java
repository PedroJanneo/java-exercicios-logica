import java.util.ArrayList;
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

        int maior, meio, menor;

        if (numeroUm > numeroDois && numeroUm > numeroTres) {
            maior = numeroUm; // Já descobrimos o maior!

            // Agora decidimos quem é o meio e o menor entre os dois que sobraram
            if (numeroDois > numeroTres) {
                meio = numeroDois;
                menor = numeroTres;
            } else {
                meio = numeroTres;
                menor = numeroDois;
            }
            if (numeroUm > numeroDois && numeroDois > numeroTres) {
                System.out.println("A ordem é: " + numeroUm + numeroDois + numeroTres);
            } else if (numeroTres > numeroDois && numeroDois > numeroUm) {
                System.out.println("A ordem é: " + numeroTres + numeroDois + numeroUm);
            } else if (numeroTres < numeroDois && numeroDois < numeroUm) {
                System.out.println("A ordem é: " + numeroDois + numeroUm + numeroTres);
            } else {
                System.out.println("A ordem é: " + numeroDois + numeroUm + numeroTres);
            }

            scanner.close();
        }
    }
}
