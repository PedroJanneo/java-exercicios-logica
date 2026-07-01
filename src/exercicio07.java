import java.util.Scanner;

public class exercicio07 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite V para verdadeiro e F para Falso");
        System.out.println("Opçaõ 1: ");
        String opcaoUm = scanner.next().toUpperCase();
        System.out.println("Opção 2: ");
        String opcaoDois = scanner.next().toUpperCase();

        if( opcaoUm.equals(opcaoDois)){
            System.out.println("Ambos possuem o mesmo valor (sejam ambos V ou ambos F)");
        } else {
            System.out.println("Os valores são diferentes");
        }

        scanner.close();
        }


    }

