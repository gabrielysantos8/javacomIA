package exercicios.ex2;

public record SaudeBemEstar(double valor) implements Imposto{
    @Override
    public double getImposto() {
        return valor * 0.015;
    }
}
