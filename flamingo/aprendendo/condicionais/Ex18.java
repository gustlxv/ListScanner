package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex18 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Porcentagem de presença:");
        double presenca = scanner.nextDouble();
        if (presenca >= 75) {
            System.out.println("Presença suficiente.");
        }
    }
}
