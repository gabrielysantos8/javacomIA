package exercicios;
import java.util.Scanner;

public class ex3 {
    // Escreva um código que receba a base e a alturade um retângulo, calcule sua área e exiba na tela

    public static void main(String[] args){
        var scanner = new Scanner(System.in);
        System.out.println("Informe a base do triângulo");
        var base = scanner.nextInt();
        System.out.println("Informe a altura do triângulo");
        var altura = scanner.nextInt();
        var area = base * altura;
        System.out.printf("a área do triângulo é %s.", area);
    }
}
