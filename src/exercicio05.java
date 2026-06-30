import java.util.Scanner;

public class exercicio05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        double salarioMinimo = 1293.20;

        System.out.println("Digite seu salario ( com centavos) : ");
        double salarioUsuario = scanner.nextDouble();

        double resultado = salarioUsuario/ salarioMinimo;

        System.out.println("Este usuario ganha " + resultado + " salarios minimos ");





        scanner.close();
    }
}
