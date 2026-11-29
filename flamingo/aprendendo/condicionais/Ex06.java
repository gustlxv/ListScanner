package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Medida em metros:");
        double metros = scanner.nextDouble();
        System.out.println("Centímetros: " + metros * 100);
    }
}
