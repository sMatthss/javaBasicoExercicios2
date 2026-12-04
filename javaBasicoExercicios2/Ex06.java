//Exercício 06 - alterando posição
//Crie um array {10, 20, 30}. Altere a segunda posição para 99 e exiba o array com for-each.

public class Ex06 {
    static void main(String[] args) {

        int [] arrayNumeros = {10, 20, 30};
        arrayNumeros[1] = 99;

        for (int numeros : arrayNumeros){
            System.out.println(numeros);
        }
    }
}
