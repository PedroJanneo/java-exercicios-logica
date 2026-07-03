import java.util.Scanner;

public class exercicio13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Diga o seu nome: ");
        String nome = scanner.next();
        System.out.println("Agora me diga sua idade: ");
        int idade = scanner.nextInt();


        if(idade < 18){
            System.out.println(nome + " você é menor de idade ");
        } else {
            System.out.println(nome + " você é maior de idade ");
        }
        scanner.close();
    }
}
