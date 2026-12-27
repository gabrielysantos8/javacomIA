package exercicios.ex1;

public sealed abstract class Ingresso permits MeiaEntrada, IngressoFamilia {

    protected double valor;
    private String name;
    private String dubbedOrSubtitled;

    public Ingresso(double valor, String name, String dubbedOrSubtitled) {
        this.valor = valor;
        this.name = name;
        this.dubbedOrSubtitled = dubbedOrSubtitled;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDubbedOrSubtitled() {
        return dubbedOrSubtitled;
    }

    public void setDubbedOrSubtitled(String dubbedOrSubtitled) {
        this.dubbedOrSubtitled = dubbedOrSubtitled;
    }

    public abstract double getValorEspecial();

}
