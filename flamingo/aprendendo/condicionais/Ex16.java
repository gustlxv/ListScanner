package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex16 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Velocidade:");
        double velocidade = scanner.nextDouble();
        if (velocidade > 80) {
            System.out.println("Você foi multado.");
        }
    }
}
