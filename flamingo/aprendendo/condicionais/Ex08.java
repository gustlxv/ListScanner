package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex08 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número:");
        double numero = scanner.nextDouble();
        System.out.println("Dobro: " + numero * 2);
        System.out.println("Metade: " + numero / 2);
    }
}
