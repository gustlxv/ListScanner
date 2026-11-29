package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex35 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Quantidade de XP:");
        int xp = scanner.nextInt();
        if (xp < 1000) {
            System.out.println("Iniciante");
        } else if (xp < 5000) {
            System.out.println("Intermediário");
        } else if (xp < 10000) {
            System.out.println("Avançado");
        } else {
            System.out.println("Lendário");
        }
    }
}
