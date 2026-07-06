import java.util.Scanner;

public class exercicio17 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Vamos calcular uma temperatura de F para C ?");
        System.out.println("Me diga a temperatura em F: ");
        double temperaturaF = scanner.nextDouble();

        double temperaturaC = (5*( temperaturaF-32)/9);

        System.out.println("Temperatura: " + temperaturaF + "F em Celsius é de: " + temperaturaC);
    }
}
