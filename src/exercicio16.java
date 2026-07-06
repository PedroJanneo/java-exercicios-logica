import java.util.Scanner;

public class exercicio16 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Para calcular seu triangulo, me diga 3 valores: ");
        System.out.println("Valor A: ");
        int ladoA = scanner.nextInt();
        System.out.println("Valor B: ");
        int ladoB = scanner.nextInt();
        System.out.println("Valor C: ");
        int ladoC = scanner.nextInt();


        if( ladoA + ladoB > ladoC && ladoA + ladoC > ladoB && ladoB + ladoC > ladoA){
            if( ladoA == ladoB && ladoB == ladoC){
                System.out.println("Este é um triangulo equilatero ");
            } else if( ladoA == ladoB){
                System.out.println("Este é um triangulo Isósceles ");
            } else{
                System.out.println("Este triangulo é escaleno");
            }
        } else {
            System.out.println("Estes valores não são validos ");
        }



        scanner.close();
    }
}
