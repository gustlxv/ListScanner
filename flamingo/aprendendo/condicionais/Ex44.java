package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex44 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Valor da compra:");
        double valor = scanner.nextDouble();
        double frete = valor >= 150 ? 0 : 20;
        System.out.println("Frete: R$ " + frete);
    }
}
