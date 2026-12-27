
package exercicios.ex2;

public class Main {

    public static void main(String[] args) {

        // Criando os objetos
        Gerente gerente = new Gerente();
        Vendedor vendedor = new Vendedor();
        Atendente atendente = new Atendente();

        // GERENTE
        System.out.println("===== GERENTE =====");

        gerente.alterarDados("Carlos", "carlos@email.com");
        gerente.alterarSenha("123");

        System.out.println("Nome: " + gerente.getName());
        System.out.println("Administrador: " + gerente.isAdministrador());

        if (gerente.realizarLogin("carlos@email.com", "123")) {
            System.out.println("Login realizado com sucesso!");
        }

        gerente.gerarRelatorioFinanceiro(vendedor, 1500.00);
        gerente.realizarLogoff();


        // VENDEDOR
        System.out.println("\n===== VENDEDOR =====");

        vendedor.alterarDados("João", "joao@email.com");
        vendedor.alterarSenha("456");

        System.out.println("Nome: " + vendedor.getName());
        System.out.println("Administrador: " + vendedor.isAdministrador());

        if (vendedor.realizarLogin("joao@email.com", "456")) {
            System.out.println("Login realizado com sucesso!");
        }

        vendedor.realizarVenda();
        vendedor.realizarVenda();
        vendedor.realizarVenda();

        System.out.println("Quantidade de vendas: " + vendedor.consultarVendas());

        vendedor.realizarLogoff();


        // ATENDENTE
        System.out.println("\n===== ATENDENTE =====");

        atendente.alterarDados("Maria", "maria@email.com");
        atendente.alterarSenha("789");

        System.out.println("Nome: " + atendente.getName());
        System.out.println("Administrador: " + atendente.isAdministrador());

        if (atendente.realizarLogin("maria@email.com", "789")) {
            System.out.println("Login realizado com sucesso!");
        }

        atendente.receberPagamentos(50.00);
        atendente.receberPagamentos(100.00);
        atendente.receberPagamentos(75.00);

        System.out.println("Valor em caixa: R$ " + atendente.getValorCaixa());

        atendente.fecharCaixa();
        atendente.realizarLogoff();

    }
}
