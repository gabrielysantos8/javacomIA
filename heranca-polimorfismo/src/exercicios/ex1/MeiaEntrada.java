package exercicios.ex1;

public non-sealed class MeiaEntrada extends Ingresso{

    public MeiaEntrada(double valor, String name, String dubbedOrSubtitled) {
        super(valor, name, dubbedOrSubtitled);
    }

    @Override
    public double getValorEspecial() {
        return this.valor / 2;
    }


}
