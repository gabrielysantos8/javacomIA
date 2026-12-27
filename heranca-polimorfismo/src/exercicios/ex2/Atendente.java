package exercicios.ex2;

public class Atendente extends Usuario{

    private double valorCaixa;
    private boolean administrador = false;
    private boolean caixaAberto = true;

    public boolean isAdministrador() {
        return administrador;
    }

    public double getValorCaixa() {
        return valorCaixa;
    }

    public void receberPagamentos(double valor) {
        this.valorCaixa += valor;
    }

    public void fecharCaixa() {
        System.out.println("O caixa está fechado, valor acumulado é: R$ " + valorCaixa);
        caixaAberto = false;
    }

}
