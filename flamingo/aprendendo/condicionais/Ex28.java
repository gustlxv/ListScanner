package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex28 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Saldo:");
        double saldo = scanner.nextDouble();
        System.out.println("Valor do saque:");
        double saque = scanner.nextDouble();
        if (saque <= saldo) {
            saldo = saldo - saque;
            System.out.println("Saque realizado com sucesso.");
            System.out.println("Saldo restante: " + saldo);
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }
}
