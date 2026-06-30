import java.util.Scanner;

public class exercicio06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Fale um numero, irei fazer o reajuste de 5% ");
        double numero  = scanner.nextDouble();
        final double VALOR_REAJUSTE = 0.05;

        double valorReajustado = numero  * VALOR_REAJUSTE;
        valorReajustado += numero;

        System.out.println("Valor reajustado: "  + valorReajustado);

        scanner.close();
    }

}
