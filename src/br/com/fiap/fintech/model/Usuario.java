package br.com.fiap.fintech.model;

public class Usuario {
    //Atributos
    private String nome;
    private String cpf;
    private String dtNascimento;
    private String email;
    private String senha;
    private int nrContaCorrente;
    private  int nrContaInvestimento;

    //Construtor sem parâmetros
    public Usuario(){
    }

    //Construtor com parâmetros
    public Usuario(String nome, String dtNascimento, String email, String cpf ,String senha, int nrContaInvestimento, int nrContaCorrente) {
        this.nome = nome;
        this.dtNascimento = dtNascimento;
        this.email = email;
        this.senha =senha;
        this.cpf = cpf;
        this.nrContaCorrente = nrContaCorrente;
        this.nrContaInvestimento = nrContaInvestimento;
    }

    //Métodos
    public void getUsuario(){
        System.out.println("Nome: "+this.getNome()+" Data de nascimento: "+this.getDtNascimento()+" E-mail: "+this.getEmail()+" CPF: "+this.getCpf());
    }



    public boolean login(String cpf, String senha) {
        if (cpf.equals(this.cpf) && senha.equals(this.senha)) {
            return true;
        } else {
            return false;
        }
    }
        //Get and Set

    //Get and Set
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getDtNascimento() {
        return dtNascimento;
    }

    public void setDtNascimento(String dtNascimento) {
        this.dtNascimento = dtNascimento;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public int getContaCorrente() {
        return nrContaCorrente;
    }

    public void setContaCorrente(int contaCorrente) {
        this.nrContaCorrente = contaCorrente;
    }

    public int getNrcontaInvestimento() {
        return nrContaInvestimento;
    }

    public void setNrcontaInvestimento(int nrcontaInvestimento) {
        this.nrContaInvestimento = nrcontaInvestimento;
    }
}

