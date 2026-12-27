package exercicios.ex1;

public non-sealed class IngressoFamilia extends Ingresso{
    private int quantPessoas;

    public IngressoFamilia(double valor, String name, String dubbedOrSubtitled, int quantPessoas) {
        super(valor, name, dubbedOrSubtitled);
        this.quantPessoas = quantPessoas;
    }

    public int getQuantPessoas() {
        return quantPessoas;
    }

    @Override
    public double getValorEspecial() {
        if (quantPessoas > 3){
            var total = this.valor * quantPessoas;
            var desconto = total * 0.05;
            return total - desconto;
        } else {
            return this.valor;
        }
    }


}
