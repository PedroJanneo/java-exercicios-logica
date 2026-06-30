import java.util.Scanner;

public class exercicio02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um numero para ser analisado ");
        int numero = scanner.nextInt();


        if( numero < 0 ){
            System.out.println("Este numero é negativo");
        } else if ( numero > 0){
            System.out.println("Este numero é positivo");
        } else {
            System.out.println("Este numero é 0");
        }
        if (numero == 0 ) {
            return;
        }else if (numero % 2 == 0){
            System.out.println("Este numero é par");
        } else {
            System.out.println("Este numero é impar");
        }
        scanner.close();
    }
}
