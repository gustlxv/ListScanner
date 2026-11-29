package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex41 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Idade:");
        int idade = scanner.nextInt();
        String mensagem = idade >= 18 ? "Maior de idade" : "Menor de idade";
        System.out.println(mensagem);
    }
}
