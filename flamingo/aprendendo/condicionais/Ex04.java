package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Nome do produto:");
        String nome = scanner.nextLine();
        System.out.println("Valor unitário:");
        double valor = scanner.nextDouble();
        System.out.println("Quantidade:");
        int quantidade = scanner.nextInt();
        System.out.println("Valor total de " + nome + ": R$ " + valor * quantidade);
    }
}
