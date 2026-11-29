package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex26 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Valor da compra:");
        double valor = scanner.nextDouble();
        if (valor >= 150) {
            System.out.println("Frete grátis.");
        } else {
            System.out.println("Frete de R$ 20,00.");
        }
    }
}
