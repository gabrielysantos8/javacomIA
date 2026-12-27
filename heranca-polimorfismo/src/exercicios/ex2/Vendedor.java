package exercicios.ex2;

public class Vendedor extends Usuario{

    private int quantVendas;
    private boolean administrador = false;

    public boolean isAdministrador() {
        return administrador;
    }

    public int consultarVendas() {
        return quantVendas;
    }

    public void realizarVenda() {
        this.quantVendas++;
    }
}
