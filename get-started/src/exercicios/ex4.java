package exercicios;

import java.util.Scanner;

public class ex4 {
    // Escreva um código que receba o nome e a idade de 2 pessoas e imprima a diferença de idade entre elas

    public static void main(String[] args){
        var scanner = new Scanner(System.in);
        System.out.println("Qual o nome da pessoa 1?");
        var name1 = scanner.next();
        System.out.println("Qual a idade da pessoa 1?");
        var age1 = scanner.nextInt();
        System.out.println("Qual o nome da pessoa 2?");
        var name2 = scanner.next();
        System.out.println("Qual a idade da pessoa 2?");
        var age2 = scanner.nextInt();

        var diferenca = age1 - age2;

        if (diferenca < 0) {
            diferenca = diferenca * -1;
        }

        System.out.printf("a difrença de idade entre elas é %s anos.", diferenca);
    }
}
