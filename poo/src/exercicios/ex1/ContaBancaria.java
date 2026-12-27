package exercicios.ex1;

public class ContaBancaria {

    private double saldo;
    private double cheque;
    private double chequeUtilizado;
    private double taxaPendente;

    // O o valor do cheque especial é definido no momento da criação da conta, de acordo com o valor depositado na conta em sua criação;
    // Se o valor depositado na criação da conta for de R$500,00 ou menos o cheque especial deve ser de R$50,00
    // Para valores acima de R$500,00 o cheque especial deve ser de 50% do valor depositado;
    public ContaBancaria(double depositoInicial) {
        if (depositoInicial < 0) {
            throw new IllegalArgumentException("Depósito inválido.");
        }

        saldo = depositoInicial;

        if (depositoInicial <= 500) {
            cheque = 50;
        } else {
            cheque = depositoInicial * 0.5;
        }
    }

    // Consultar saldo
    public double consultarSaldo(){ return saldo; }

    // consultar cheque especial
    public double consultarCheque(){ return cheque; }

    // Depositar dinheiro;
    public void deposito(double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido.");
            return;
        }

        saldo += valor;

        if (chequeUtilizado > 0) {
            chequeUtilizado = Math.max(0, chequeUtilizado - valor);
        }

        cobrarTaxa();
    }

    // Sacar dinheiro;
    public void saque(double valor){
        if (saldo + cheque >= valor){
            saldo -= valor;
        } else {
            System.out.println("Saldo insuficiente");
        }
    }

    // Pagar um boleto.
    public void pagarBoleto(double valor){
        if (saldo + cheque >= valor){
            saldo -= valor;
        } else {
            System.out.println("Saldo insuficiente");
        }
    }

    // Verificar se a conta está usando cheque especial.
    public boolean verificarUsoDoCheque(){
        return saldo < 0;
    }

    // A conta bancária deve ter um limite de cheque especial somado ao saldo da conta;
    public void Limit(){
        if (saldo + cheque >= 20.000){
            System.out.println("O limite da conta foi atingido");
        }
    }

    // Caso o limite de cheque especial seja usado, assim que possível a conta deve cobrar uma taxa de 20% do valor usado do cheque especial.
    public void cobrarTaxa(){
        if (chequeUtilizado == 0 && taxaPendente > 0
                && saldo >= taxaPendente) {

            saldo -= taxaPendente;
            taxaPendente = 0;
        }
    }

}
