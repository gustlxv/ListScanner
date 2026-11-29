package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Nota:");
        double nota = scanner.nextDouble();
        if (nota >= 7) {
            System.out.println("Aluno aprovado.");
        }
    }
}
