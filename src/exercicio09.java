import java.util.Scanner;

public class exercicio09 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bem vindo a calculadora IMC ");
        System.out.println("Para calcularmos seu IMC, precisamos da sua altura e seu peso, consegue me passar? ");
        System.out.println("Digite seu peso: ");
        double peso = scanner.nextDouble();
        System.out.println("Agora sua altura: ");
        double altura = scanner.nextDouble();

        System.out.println("Calculando...");
        double imc = peso / (altura * altura);
        System.out.println("Seu IMC é de " + imc);

        if (imc < 18.5) {
            System.out.println("Abaixo do peso...");
        } else if (imc <= 24.9) {
            System.out.println("Peso ideal ");
            System.out.println("Parabens!");
        } else if (imc <= 29.9) {
            System.out.println("Levemente acima do peso");
        } else if (imc <= 34.9) {
            System.out.println("Obesidade de grau I");
        } else if (imc <= 39.9) {
            System.out.println("Obesidade de grau II ( severa )");
        } else {
            System.out.println("Obesidade grau III (severa)");
    }

        scanner.close();
}

    }

