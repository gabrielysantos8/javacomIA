package exercicios.ex2;

public class Gerente extends Usuario{

    private boolean administrador = true;

    public boolean isAdministrador() {
        return administrador;
    }

    public int consultarVendas(Vendedor vendedor) {
        return vendedor.consultarVendas();
    }

    public void gerarRelatorioFinanceiro(Vendedor vendedor, double valorTotal) {
        System.out.println("Relatório Financeiro");
        System.out.println("Quantidade total de vendas: " + vendedor.consultarVendas());
        System.out.println("Valor total: R$ " + valorTotal);
    }

}
