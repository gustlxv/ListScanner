package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex25 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Idade:");
        int idade = scanner.nextInt();
        System.out.println("Possui CNH? (true ou false)");
        boolean cnh = scanner.nextBoolean();
        if (idade >= 18 && cnh) {
            System.out.println("Pode dirigir.");
        } else {
            System.out.println("Não pode dirigir.");
        }
    }
}
