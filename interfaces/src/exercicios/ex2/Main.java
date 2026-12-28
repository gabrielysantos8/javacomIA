package exercicios.ex2;

import exercicios.ex3.GeometricForm;

import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){

        int option = -1;
        Imposto imposto = null;
        while (true){
            System.out.println("Escolha o imposto para calcular");
            System.out.println("1 - Alimentação");
            System.out.println("2 - Saúde e Bem-estar");
            System.out.println("3 - Vestuário");
            System.out.println("4 - Cultura");
            System.out.println("5 - Sair");
            option = scanner.nextInt();
            if (option == 1) {
                imposto = impostoAlimetacao();
            } else if (option == 2) {
                imposto = impostoSaudeBemEstar();
            } else if (option == 3){
                imposto = impostoVestuario();
            } else if (option == 4) {
                imposto = impostoCultura();
            } else if (option == 5){
                break;
            }else {
                System.out.println("Opção inválida");
                continue;
            }
            System.out.println("O valor do imposto é " + imposto.getImposto());

        }
    }

    private static Imposto impostoAlimetacao(){
        System.out.println("Informe o valor do produto:");
        var valor = scanner.nextDouble();
        return new Alimentacao(valor);
    }

    private static Imposto impostoSaudeBemEstar(){
        System.out.println("Informe o valor do produto/serviço:");
        var valor = scanner.nextDouble();
        return new SaudeBemEstar(valor);
    }


    private static Imposto impostoVestuario(){
        System.out.println("Informe o valor do produto:");
        var valor = scanner.nextDouble();
        return new Vestuario(valor);
    }

    private static Imposto impostoCultura(){
        System.out.println("Informe o valor do produto:");
        var valor = scanner.nextDouble();
        return new Cultura(valor);
    }


}
