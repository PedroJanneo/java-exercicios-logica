public class exercicio19 {
    public static void main(String[] args) {

        for( int contador = 1; contador <= 10; contador++){
            System.out.println("Tabuada do " + contador );

            for(int contadorDois = 1; contadorDois <= 10; contadorDois++){
                System.out.println( contador + " * " + contadorDois + " = " + contador*contadorDois);
            }
        }
    }
}
