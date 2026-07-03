import java.util.Scanner;

public class exercicio12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual valor do produto? ");
        double valorProduto = scanner.nextDouble();
        System.out.println("Qual será a forma de pagamento?: ");
        System.out.println("Digite o numero: ");
        System.out.println(
                " 1 - À Vista em Dinheiro ou Pix, recebe 15% de desconto\n" +
                "\n" +
                " 2 - À Vista no cartão de crédito, recebe 10% de desconto\n" +
                "\n" +
                " 3 - Parcelado no cartão em duas vezes, preço normal do produto sem juros\n" +
                "\n" +
                " 4 - Parcelado no cartão em três vezes ou mais, preço normal do produto mais juros de 10%"
        );
         int metodoPagamento = scanner.nextInt();
         double valorProdutoFinal;
         double desconto;
         double juros;

         if(metodoPagamento == 1 ){
             desconto = valorProduto * 15 / 100;
             valorProdutoFinal = valorProduto - desconto;
             System.out.println("Valor do produto: " + valorProdutoFinal);
        } else if ( metodoPagamento == 2 ){
             desconto = valorProduto * 10 / 100;
             valorProdutoFinal = valorProduto - desconto;
             System.out.println("Valor do produto: " + valorProdutoFinal);
         } else if( metodoPagamento == 3 ){
             valorProdutoFinal = valorProduto;
             System.out.println("Valor do produto: " + valorProdutoFinal);
         } else if (metodoPagamento == 4){
             juros = valorProduto * (10 / 100);
            valorProdutoFinal = valorProduto + juros;
             System.out.println("Valor do produto: " + valorProdutoFinal);
        } else{
            System.out.println("Metodo de pagamento invalido ");
        }



        scanner.close();
    }
}
