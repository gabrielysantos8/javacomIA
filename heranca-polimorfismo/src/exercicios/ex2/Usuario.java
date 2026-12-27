package exercicios.ex2;

public class Usuario {

    private String name;
    private String email;
    private String senha;
    private boolean logado = false;

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getSenha() {
        return senha;
    }

    public boolean realizarLogin(String email, String senha) {
        if (email != null && senha != null &&
                email.equals(this.email) && senha.equals(this.senha)) {
            this.logado = true;
            return true;
        }

        return false;
    }

    public void realizarLogoff(){
        this.logado = false;
    }

    public void alterarSenha(String novaSenha){
        this.senha = novaSenha;
    }

    public void alterarDados(String novoNome, String novoEmail) {
        this.name = novoNome;
        this.email = novoEmail;
    }

}
