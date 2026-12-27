package exercicios;

import java.util.Scanner;

public class ex8 {
    // Escreva um código onde o usuário informa um número inicial, posteriormente irá informar outros N números,
    // a execução do código irá continuar até que o número informado dividido pelo primeiro número tenha resto
    // diferente de 0 na divisão, números menores que o primeiro número devem ser ignorados

    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Informe um número:");
        var n = scanner.nextInt();

        if (n == 0) {
            System.out.println("Erro: O número inicial não pode ser zero.");
        }

        System.out.println("Informe outro número:");
        var n2 = scanner.nextInt();

        if (n2 < n) {
            System.out.println("Número ignorado (menor que o inicial).");
        }

        while (n2 % n != 0) {
            System.out.println("Informe outro número:");
            n2 = scanner.nextInt();

            if (n2 < n) {
                System.out.println("Número ignorado (menor que o inicial).");
                continue;
            }
        }
    }

    // resolução do professor:
    /* public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Informe um número");
        var number = scanner.nextInt();
        while (true){
            System.out.println("Informe o número para verificação");
            var toVerify = scanner.nextInt();
            if (toVerify < number){
                System.out.printf("Infome um número maior que %s \n", number);
                continue;
            }
            var result = toVerify % number;
            System.out.printf("%s %% %s = %s \n", toVerify, number, result);
            if (result != 0) break;
        }
    }*/

}
