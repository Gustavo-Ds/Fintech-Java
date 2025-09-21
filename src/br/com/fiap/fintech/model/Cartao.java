package br.com.fiap.fintech.model;

public abstract class Cartao{
    private String dtValidade;
    private String numero;
    private String cvv;
    private ContaCorrente conta;
    private String senha;

    //Construtor padrao
    public Cartao(){}

    //Construtor com parâmetros
    public Cartao(String dtValidade, String numero, String cvv, ContaCorrente conta, String senha){
        this.dtValidade = dtValidade;
        this.numero = numero;
        this.cvv = cvv;
        this.conta = conta;
        this.senha = senha;

    }

    public abstract void exibirCartao();
    public abstract  void compra(double valorCompra);


    //GET and Set


    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getDtValidade() {
        return dtValidade;
    }

    public void setDtValidade(String dtValidade) {
        this.dtValidade = dtValidade;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }

    public ContaCorrente getConta() {
        return conta;
    }

    public void setConta(ContaCorrente conta) {
        this.conta = conta;
    }
}