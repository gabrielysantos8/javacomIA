package exercicios.ex2;

public record Cultura(double valor) implements Imposto{
    @Override
    public double getImposto() {
        return valor * 0.04;
    }
}
