package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex43 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Número inteiro:");
        int numero = scanner.nextInt();
        String mensagem = numero % 2 == 0 ? "Par" : "Ímpar";
        System.out.println(mensagem);
    }
}
