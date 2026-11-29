package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex20 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Está logado? (true ou false)");
        boolean logado = scanner.nextBoolean();
        if (logado) {
            System.out.println("Bem-vindo ao sistema.");
        }
    }
}
