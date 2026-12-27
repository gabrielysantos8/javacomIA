package exercicios.ex1;

public class Main {

    public static void main(String[] args){
        MeiaEntrada meioIngresso = new MeiaEntrada(23, "Harry Potter", "Legendado");
        IngressoFamilia ingressoFamilia = new IngressoFamilia(23, "Homem aranha", "Dublado", 4);

        System.out.println("Informações do meio ingresso");
        System.out.println(meioIngresso.getName());
        System.out.println(meioIngresso.getDubbedOrSubtitled());
        System.out.println(meioIngresso.getValorEspecial());

        System.out.println("Informações do ingresso família");
        System.out.println(ingressoFamilia.getName());
        System.out.println(ingressoFamilia.getDubbedOrSubtitled());
        System.out.println(ingressoFamilia.getQuantPessoas());
        System.out.println(ingressoFamilia.getValorEspecial());
    }
}
