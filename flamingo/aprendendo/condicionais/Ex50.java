package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex50 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("1 - Básico - R$ 29,90");
        System.out.println("2 - Intermediário - R$ 59,90");
        System.out.println("3 - Premium - R$ 99,90");
        System.out.println("Plano escolhido:");
        int opcao = scanner.nextInt();
        System.out.println("Quantidade de meses:");
        int meses = scanner.nextInt();
        String plano;
        double mensalidade;
        switch (opcao) {
            case 1:
                plano = "Básico";
                mensalidade = 29.9;
                break;
            case 2:
                plano = "Intermediário";
                mensalidade = 59.9;
                break;
            case 3:
                plano = "Premium";
                mensalidade = 99.9;
                break;
            default:
                System.out.println("Plano inválido.");
                return;
        }
        double total = mensalidade * meses;
        double desconto = 0;
        if (meses >= 12) {
            desconto = total * 0.10;
        }
        System.out.println("Plano: " + plano);
        System.out.println("Valor mensal: R$ " + mensalidade);
        System.out.println("Quantidade de meses: " + meses);
        System.out.printf("Valor sem desconto: R$ %.2f%n", total);
        System.out.printf("Valor do desconto: R$ %.2f%n", desconto);
        System.out.printf("Valor final do contrato: R$ %.2f%n", total - desconto);
    }
}
