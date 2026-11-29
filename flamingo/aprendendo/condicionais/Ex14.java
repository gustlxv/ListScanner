package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Quantidade em estoque:");
        int quantidade = scanner.nextInt();
        if (quantidade > 0) {
            System.out.println("Produto disponível para venda.");
        }
    }
}
