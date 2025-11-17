package sample.model;

public class Login extends Usuario {
    private String senha;

    public void setSenha(String senha){
        this.senha = senha;
    }

    public String getSenha() {
        return senha;
    }
}
