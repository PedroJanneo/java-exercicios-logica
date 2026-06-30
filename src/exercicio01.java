import java.util.Scanner;

public class exercicio01{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("Digite o valor da variavel A: ");
        int a = scanner.nextInt();
        System.out.println("Digite o valor da variavel B: ");
        int b = scanner.nextInt();
        System.out.println("Digite o valor da variavel C ");
        int c = scanner.nextInt();
        int soma = a + b;


        System.out.println("Valor da soma de A e B" + soma);


        if ( soma < c ) {
            System.out.println("A soma entre A e B é de " + soma + " e ela é menor que o valor C que é de " + c);
        }






        scanner.close();
    }
}

