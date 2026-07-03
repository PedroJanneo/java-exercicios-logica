import java.util.Scanner;

public class exercicio11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String nome = scanner.next();
        System.out.println("Digite suas notas: ");
        System.out.println("Nota 1: ");
        double notaUm = scanner.nextDouble();
        System.out.println("Nota 2: ");
        double notaDois = scanner.nextDouble();
        System.out.println("Nota 3: ");
        double notaTres = scanner.nextDouble();
        System.out.println("Nota 4: ");
        double notaQuatro = scanner.nextDouble();

        double media = (notaUm + notaDois + notaTres + notaQuatro ) / 4 ;
        System.out.println(nome + " sua nota é " + media );

        if (media >= 7) {
            System.out.println("Você foi aprovado ");
        } else {
            System.out.println("Você foi reprovado ");
        }

        scanner.close();
    }
}
