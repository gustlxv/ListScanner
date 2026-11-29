package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex29 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Valor da compra:");
        double valor = scanner.nextDouble();
        if (valor >= 200) {
            valor = valor - valor * 0.10;
        }
        System.out.println("Valor final: R$ " + valor);
    }
}
