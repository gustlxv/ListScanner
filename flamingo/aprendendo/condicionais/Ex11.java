package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Idade:");
        int idade = scanner.nextInt();
        if (idade >= 18) {
            System.out.println("Entrada permitida.");
        }
    }
}
