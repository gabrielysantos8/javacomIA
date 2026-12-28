package exercicios.ex2;

public record Vestuario(double valor) implements Imposto{
    @Override
    public double getImposto() {
        return valor * 0.025;
    }
}
