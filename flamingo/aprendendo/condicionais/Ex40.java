package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex40 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Total gasto no mês:");
        double total = scanner.nextDouble();
        if (total <= 100) {
            System.out.println("Cliente comum");
        } else if (total <= 500) {
            System.out.println("Cliente bronze");
        } else if (total <= 1000) {
            System.out.println("Cliente prata");
        } else {
            System.out.println("Cliente ouro");
        }
    }
}
