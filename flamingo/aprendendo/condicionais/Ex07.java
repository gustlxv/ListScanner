package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex07 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Valor por hora:");
        double valorHora = scanner.nextDouble();
        System.out.println("Horas trabalhadas:");
        double horas = scanner.nextDouble();
        System.out.println("Salário bruto: R$ " + valorHora * horas);
    }
}
