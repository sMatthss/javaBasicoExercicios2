//Exercício 09 - for-each
//Crie um array de quatro produtos e exiba cada nome usando for-each.

public class Ex09 {
    static void main(String[] args) {

        String[] arrayProdutos = {"Caneta", "Lápis", "Caderno", "Borracha"};

        for(String produto : arrayProdutos){
            System.out.println(produto);
        }
    }
}
