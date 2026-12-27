package exercicios;

import java.time.OffsetDateTime;
import java.util.Scanner;

public class ex1 {
    // Escreva um código que receba o nome e o ano de nascimento de alguém
    // e imprima na tela a seguinte mensagem: "Olá 'Fulano' você tem 'X' anos"

    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Informe seu nome");
        var name = scanner.next();
        System.out.println("informe o ano que você nasceu");
        var anoNasc = scanner.nextInt();
        var anoAtual = OffsetDateTime.now().getYear();
        var age = anoAtual - anoNasc;
        System.out.printf("Óla %s, você tem %s anos!", name,age);
    }
}