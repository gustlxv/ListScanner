package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Nome do aluno:");
        String nome = scanner.nextLine();
        System.out.println("Idade:");
        int idade = scanner.nextInt();
        System.out.println("Nota final:");
        double nota = scanner.nextDouble();
        System.out.println(nome + " tem " + idade + " anos e sua nota final é " + nota);
    }
}
