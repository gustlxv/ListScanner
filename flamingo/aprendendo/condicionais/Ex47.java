package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex47 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("1 - Hambúrguer - R$ 25,00");
        System.out.println("2 - Pizza - R$ 40,00");
        System.out.println("3 - Salada - R$ 18,00");
        System.out.println("4 - Refrigerante - R$ 8,00");
        System.out.println("Opção:");
        int opcao = scanner.nextInt();
        System.out.println("Quantidade:");
        int quantidade = scanner.nextInt();
        double preco;
        switch (opcao) {
            case 1:
                preco = 25;
                break;
            case 2:
                preco = 40;
                break;
            case 3:
                preco = 18;
                break;
            case 4:
                preco = 8;
                break;
            default:
                System.out.println("Opção inválida.");
                return;
        }
        System.out.println("Total do pedido: R$ " + preco * quantidade);
    }
}
