//Exercício 08 - for tradicional com array
//Percorra um array de cinco notas exibindo índice e valor de cada posição.

public class Ex08 {
    static void main(String[] args) {

        int[] arrayNotas = {2, 3, 5, 4, 10};

        for(int i = 0; i < arrayNotas.length; i++){
            System.out.println("Índice: " + i + " Nota: " + arrayNotas[i]);
        }
    }
}
