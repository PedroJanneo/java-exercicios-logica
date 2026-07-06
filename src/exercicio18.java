public class exercicio18 {
    public static void main(String[] args) {

        double alturaFrancisco = 1.50;
        double alturaSara = 1.10;
        int ano = 0;

        while( alturaSara < alturaFrancisco ){
            ano++;
            alturaSara += 0.03;
            alturaFrancisco += 0.02;
        }
        System.out.println("Forem necessário " + ano + " anos. Para altura de Sara seja maior que Francisco ");
        System.out.println("Altura Sara: " + alturaSara);
        System.out.println("Altura Francisco: " + alturaFrancisco);
    }
}
