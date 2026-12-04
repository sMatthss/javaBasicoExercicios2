//Exercício 01 - break básico
//Use for para exibir números de 1 a 10, mas encerre a repetição quando o contador chegar a 6.

public class Ex01 {
    static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            if (i < 6) {
                System.out.println(i);
                continue;
            } else {
                break;
            }
        }
    }
}
