package exercicios.ex2;

import java.util.Scanner;

public class Main {
    private final static Scanner scanner = new Scanner(System.in);
    private static Carro carro;

    public static void main(String[] args){

        carro = new Carro();

        var option = -1;

        do {
            System.out.println("\nEscolha uma das opções:");
            System.out.println("1 - Ligar o carro");
            System.out.println("2 - Desligar o carro");
            System.out.println("3 - Acelerar");
            System.out.println("4 - Diminuir velocidade");
            System.out.println("5 - Virar o carro");
            System.out.println("6 - Verificar velocidade");
            System.out.println("7 - Aumentar a marcha");
            System.out.println("8 - Diminuir a marcha");
            System.out.println("0 - Sair");

            option = scanner.nextInt();

            switch (option) {
                case 1 -> ligarCarro();
                case 2 -> desligarCarro();
                case 3 -> acelerar();
                case 4 -> diminuirVelocidade();
                case 5 -> carro.virarCarro();
                case 6 -> verificarVelocidade();
                case 7 -> aumentarMarcha();
                case 8 -> diminuirMarcha();
                case 0 -> System.exit(0);
                default -> System.out.println("Opção inválida");
            }

        } while (true);
    }

    private static void ligarCarro(){
        carro.ligarCarro();
        System.out.println("O carro está ligado.");
    }

    private static void desligarCarro(){
        if (carro.desligarCarro()) {
            System.out.println("O carro está desligado.");
        }
    }

    private static void acelerar(){
        if (carro.acelerar()) {
            System.out.println("O carro acelerou.");
        }
    }

    private static void diminuirVelocidade(){
        if (carro.diminuirVelocidade()) {
            System.out.println("O carro diminuiu a velocidade.");
        }
    }

    private static void verificarVelocidade(){
        var velocidade = carro.verificarVelocidade();
        System.out.println("A velocidade do carro está em " + velocidade + " km/h.");
    }

    private static void aumentarMarcha(){
        if (carro.aumentarMarcha()) {
            System.out.println("Você aumentou a marcha.");
        }
    }

    private static void diminuirMarcha(){
        if (carro.diminuirMarcha()) {
            System.out.println("Você diminuiu a marcha.");
        }
    }

}
