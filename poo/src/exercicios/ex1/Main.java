package exercicios.ex1;
import java.util.Scanner;

public class Main {

    private final static Scanner scanner = new Scanner(System.in);
    private static ContaBancaria conta;

    public static void main(String[] args){
        System.out.println("Informe o depósito inicial:");
        double depositoInicial = scanner.nextDouble();

        conta = new ContaBancaria(depositoInicial);

        var option = -1;

        do {
            System.out.println("\nEscolha uma das opções:");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Consultar cheque especial");
            System.out.println("3 - Depositar dinheiro");
            System.out.println("4 - Sacar dinheiro");
            System.out.println("5 - Pagar boleto");
            System.out.println("6 - Verificar uso do cheque especial");
            System.out.println("0 - Sair");

            option = scanner.nextInt();

            switch (option) {
                case 1 -> consultarSaldo();
                case 2 -> consultarCheque();
                case 3 -> depositar();
                case 4 -> sacar();
                case 5 -> pagarBoleto();
                case 6 -> verificarCheque();
                case 0 -> System.exit(0);
                default -> System.out.println("Opção inválida");
            }

        } while (true);
    }

    private static void consultarSaldo() {
        var saldo = conta.consultarSaldo();
        System.out.println("Saldo atual: R$ " + saldo);
    }

    private static void consultarCheque() {
        var cheque = conta.consultarCheque();
        System.out.println("Limite do cheque especial: R$ " + cheque);
    }

    private static void depositar() {
        System.out.println("Informe o valor do depósito:");
        double valor = scanner.nextDouble();
        conta.deposito(valor);
    }

    private static void sacar() {
        System.out.println("Informe o valor do saque:");
        double valor = scanner.nextDouble();
        conta.saque(valor);
    }

    private static void pagarBoleto() {
        System.out.println("Informe o valor do boleto:");
        double valor = scanner.nextDouble();
        conta.pagarBoleto(valor);
    }

    private static void verificarCheque() {
        var usandoCheque = conta.verificarUsoDoCheque();
        System.out.println(
                usandoCheque
                        ? "A conta está utilizando o cheque especial."
                        : "A conta não está utilizando o cheque especial."
        );
    }

}

