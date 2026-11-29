package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Nome:");
        String nome = scanner.nextLine();
        System.out.println("Cargo:");
        String cargo = scanner.nextLine();
        System.out.println("Salário:");
        double salario = scanner.nextDouble();
        System.out.println("Está ativo? (true ou false)");
        boolean ativo = scanner.nextBoolean();
        System.out.println("Nome: " + nome + ", cargo: " + cargo + ", salário: " + salario + ", ativo: " + ativo);
    }
}
