package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex17 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Valor da compra:");
        double valor = scanner.nextDouble();
        if (valor >= 100) {
            System.out.println("Cliente ganhou desconto.");
        }
    }
}
