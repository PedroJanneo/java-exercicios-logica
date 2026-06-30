import java.util.Scanner;

public class exercicio03 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        System.out.println("Escreva o valor da A ");
        int a = scanner.nextInt();
        System.out.println("Escreva o valor do B ");
        int b = scanner.nextInt();

        int c;

        if (a == b ){
            System.out.println("Vamos somar o valor A e B");
            c = a + b;

        } else{
            System.out.println("Vamos  multiplicar o valor A por B ");
            c = a * b;

        }
        System.out.println("resultado disso é " + c);
        scanner.close();
    }
}
