package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ano de nascimento:");
        int anoNascimento = scanner.nextInt();
        int idade = 2026 - anoNascimento;
        System.out.println("Idade aproximada: " + idade);
    }
}
