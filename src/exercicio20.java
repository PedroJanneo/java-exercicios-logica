import java.util.Scanner;

public class exercicio20 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Escolha um numero, para acessar sua tabuada: ");
        int escolhaUsuario = scanner.nextInt();

        System.out.println("TABUADA do " + escolhaUsuario + ": ");
        for( int contador = 1; contador <=10; contador++){
            int resultado = escolhaUsuario*contador;

            System.out.println(escolhaUsuario + " * " + contador + " = " + resultado );
        }
    }
}
