import java.util.Scanner;

public class exercicio15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Diga o ano que voce nasceu: ");
        int anoNascimento = scanner.nextInt();
        final int ANO_ATUAL = 2026;

        int idade = ANO_ATUAL - anoNascimento;


        int mesesVividos = idade * 12;


        int diasVividos = idade * 365;
        System.out.println(idade + " anos, " + mesesVividos + " meses " + diasVividos + " dias de vida");





        scanner.close();
    }
}
