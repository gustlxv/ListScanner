package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex49 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("1 - Gasolina - R$ 5,80");
        System.out.println("2 - Etanol - R$ 4,20");
        System.out.println("3 - Diesel - R$ 6,00");
        System.out.println("Tipo de combustível:");
        int opcao = scanner.nextInt();
        System.out.println("Quantidade de litros:");
        double litros = scanner.nextDouble();
        double preco;
        switch (opcao) {
            case 1:
                preco = 5.8;
                break;
            case 2:
                preco = 4.2;
                break;
            case 3:
                preco = 6.0;
                break;
            default:
                System.out.println("Opção inválida.");
                return;
        }
        System.out.println("Total a pagar: R$ " + preco * litros);
    }
}
