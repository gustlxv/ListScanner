package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex36 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Peso em kg:");
        double peso = scanner.nextDouble();
        System.out.println("Altura em metros:");
        double altura = scanner.nextDouble();
        double imc = peso / (altura * altura);
        System.out.println("IMC: " + imc);
        if (imc < 18.5) {
            System.out.println("Abaixo do peso");
        } else if (imc < 25) {
            System.out.println("Peso normal");
        } else if (imc < 30) {
            System.out.println("Sobrepeso");
        } else {
            System.out.println("Obesidade");
        }
    }
}
