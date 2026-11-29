package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex45 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Salário:");
        double salario = scanner.nextDouble();
        double bonus = salario < 3000 ? 500 : 200;
        System.out.println("Salário: R$ " + salario);
        System.out.println("Bônus: R$ " + bonus);
        System.out.println("Total: R$ " + (salario + bonus));
    }
}
