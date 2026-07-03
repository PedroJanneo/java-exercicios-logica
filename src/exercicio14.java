import java.util.Scanner;

public class exercicio14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("diga o valor de A: ");
        int a = scanner.nextInt();
        System.out.println("Agora o valor de B: ");
        int b = scanner.nextInt();

        System.out.println("Antes: ");
        System.out.println("A é " + a);
        System.out.println("B é " + b);

        int d = a;
        System.out.println("Agora vou trocar ambas de valor: ");
        a = b;
        b = d;
        System.out.println("Depois: ");
        System.out.println("Variavel A: " + a);
        System.out.println("Variavel B: " + b);



    scanner.close();
    }
}
