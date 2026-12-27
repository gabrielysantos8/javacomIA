package exercicios;

import java.util.Scanner;

public class ex2 {
    // Escreva um código que receba o tamanho do lado de um quadrado, calcule sua área e exiba na tela

    public static void main(String[] args){
        var scanner = new Scanner(System.in);
        System.out.println("informe o lado do quadrado");
        var lado = scanner.nextInt();
        var area = lado * lado;
        System.out.printf("A área do quadrado é %s.", area);
    }
}
