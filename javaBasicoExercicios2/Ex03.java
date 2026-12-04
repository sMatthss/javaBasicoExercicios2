//Exercício 03 - ignorando múltiplos
//Exiba de 1 a 20, ignorando com continue todos os múltiplos de 4.

public class Ex03 {
    static void main(String[] args) {
        for (int i = 1; i <= 20; i++) {
            if (i % 4 == 0) {
                continue;
            } else {
                System.out.println(i);
            }
        }
    }
}
