import java.util.Scanner;

public class exercicio10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Diga suas notas: ");
        System.out.println("Nota 1: ");
        double notaUm = scanner.nextDouble();
        System.out.println("Nota 2: ");
        double notaDois = scanner.nextDouble();
        System.out.println("Nota 3: ");
        double notaTres = scanner.nextDouble();

        double media = (notaUm + notaDois + notaTres ) / 3 ;

        System.out.println("Sua media é de : " + media);

        scanner.close();
    }
}
