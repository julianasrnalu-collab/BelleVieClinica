package sample.model;

public class Usuario {
    private int idUsu;
    private String nomeUsu;
    private String cpf;
    private String email;
    private String endereco;
    private String tel;
    private String dtNasc;

    public void setIdUsu(int idUsu){
        this.idUsu = idUsu;
    }

    public int getIdUsu() {
        return idUsu;
    }

    public void setNomeUsu(String nome){
        this.nomeUsu = nome;
    }

    public String getNomeUsu() {
        return nomeUsu;
    }

    public void setCpf(String cpf){
        this.cpf = cpf;
    }

    public String getCpf() {
        return cpf;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEndereco(String endereco){
        this.endereco = endereco;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setTel(String tel){
        this.tel = tel;
    }

    public String getTel() {
        return tel;
    }

    public void setDtNasc (String dtNasc){
        this.dtNasc = dtNasc;
    }

    public String getDtNasc() {
        return dtNasc;
    }
}