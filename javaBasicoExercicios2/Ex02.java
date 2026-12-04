//Exercício 02 - continue básico
//Use for de 1 a 10 e não exiba o número 5.

public class Ex02 {
    static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                continue;
            } else {
                System.out.println(i);
            }
        }
    }
}
