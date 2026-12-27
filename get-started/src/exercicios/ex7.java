package exercicios;

import java.util.Scanner;

public class ex7 {
    // Escreva um código que o usuário entre com um primeiro número, um segundo número maior que o primeiro,
    // escolha entre a opção par e impar, com isso o código deve informar todos os números pares ou ímpares
    // (de acordo com a seleção inicial) no intervalo de números informados, incluindo os números informados
    // e em ordem decrescente;

    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Informe um número");
        var num1 = scanner.nextInt();
        System.out.println("Informe outro número, maior que o primeiro número");
        var num2 = scanner.nextInt();

        while (num2 <= num1) {
            System.out.println("Informe um número maior que o primeiro número, por favor");
            num2 = scanner.nextInt();
        }

        System.out.println("Escolha a opção (1 - Ímpar | 2 - Par)");
        var pi = scanner.nextInt();

        System.out.println("\nResultado em ordem decrescente:");

        for (var i = num2; i >= num1; i--){
            if (pi == 2 && i % 2 == 0){
                System.out.print(i + "\n");
            } else if (pi == 1 && i % 2 != 0) {
                System.out.print(i + "\n");
            }
        } // apanhei ta! python mt melhor ok
    }
}
