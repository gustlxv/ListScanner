package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex37 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Valor da compra:");
        double valor = scanner.nextDouble();
        double desconto;
        if (valor <= 100) {
            desconto = 0;
        } else if (valor <= 300) {
            desconto = valor * 0.05;
        } else if (valor <= 500) {
            desconto = valor * 0.10;
        } else {
            desconto = valor * 0.15;
        }
        System.out.println("Valor original: R$ " + valor);
        System.out.println("Desconto: R$ " + desconto);
        System.out.println("Valor final: R$ " + (valor - desconto));
    }
}
