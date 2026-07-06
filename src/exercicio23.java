import java.util.Scanner;

public class exercicio23 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o valor por aula: ");
        double valorPorAula = scanner.nextDouble();
        System.out.println("Quantas aulas por mês foram dadas: ");
        double numeroAulasNoMes = scanner.nextDouble();
        System.out.println("Valor de desconto do INSS ");
        double descontoINSS = scanner.nextDouble();

        double salarioBruto = valorPorAula * numeroAulasNoMes;

        double valorDesconto = salarioBruto * (descontoINSS/100);

        double salarioLiquido = salarioBruto - valorDesconto;

        System.out.println("Seu salario liquido é de: " + salarioLiquido);



        scanner.close();
    }
}
