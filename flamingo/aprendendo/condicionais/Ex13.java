package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Saldo:");
        double saldo = scanner.nextDouble();
        if (saldo > 0) {
            System.out.println("Você possui saldo disponível.");
        }
    }
}
