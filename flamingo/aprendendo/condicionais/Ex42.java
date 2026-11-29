package flamingo.aprendendo.condicionais;

import java.util.Scanner;

public class Ex42 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Nota:");
        double nota = scanner.nextDouble();
        String mensagem = nota >= 7 ? "Aprovado" : "Reprovado";
        System.out.println(mensagem);
    }
}
