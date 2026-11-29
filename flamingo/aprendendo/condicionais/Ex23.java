package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex23 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Saldo:");
        double saldo = scanner.nextDouble();
        System.out.println("Valor do produto:");
        double valor = scanner.nextDouble();
        if (saldo >= valor) {
            System.out.println("Compra aprovada.");
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }
}
