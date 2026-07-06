import java.util.Scanner;

public class exercicio22 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite 2 numeros, para descobrirmos o Quociente e o Resto ");
        System.out.println("Numero um: ");
        int escolhaUm = scanner.nextInt();
        System.out.println("Numero dois: ");
        int escolhaDois = scanner.nextInt();

        if( escolhaDois == 0  ){
            System.out.println("Não é possivel fazer divisao por 0");
        } else {
            int quociente = escolhaUm / escolhaDois;
            int resto = escolhaUm % escolhaDois;

            System.out.println("Quociente: " + quociente);
            System.out.println("Resto: " + resto);
        }

        scanner.close();
    }
}
