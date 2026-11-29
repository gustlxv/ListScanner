package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Temperatura:");
        double temperatura = scanner.nextDouble();
        if (temperatura > 30) {
            System.out.println("Está muito quente hoje.");
        }
    }
}
