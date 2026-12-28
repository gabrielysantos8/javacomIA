package exercicios.ex2;

public record Alimentacao(double valor) implements Imposto{
    @Override
    public double getImposto() {
        return valor * 0.01;
    }
}
