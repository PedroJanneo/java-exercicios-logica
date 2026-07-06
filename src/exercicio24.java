import java.util.Scanner;

public class exercicio24 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Quantas horas de viagem? ");
        double horasViagem = scanner.nextDouble();
        System.out.println("Velocidade do percurso? ");
        double velocidadeCarro = scanner.nextDouble();

        double distancia = horasViagem * velocidadeCarro;

        double litrosUsados = distancia/12;

        System.out.println("Tempo gasto: " + horasViagem + " horas");
        System.out.println("Velocidade média: " + velocidadeCarro + " km/h");
        System.out.println("Distância da viagem: " + distancia + " km");
        System.out.println("Gastou: " + litrosUsados + " litros nesta viagem");




        scanner.close();
    }
}
