package br.com.fiap.fintech.model;


public abstract class Conta {
    private int numero;
    private String instituicao;
    private double saldo;
    private Usuario dono;
    private String nrCartaoDebito;
    private String nrCartaoCredito;


    //Construtor sem parâmentros

    public Conta(){
    }

    //Construtor com parâmetros
    public Conta(int numero, String instituicao, double saldo, Usuario dono,String nrCartaoDebito,String nrCartaoCredito){
        this.numero=numero;
        this.instituicao=instituicao;
        this.saldo = saldo;
        this.dono=dono;
        this.nrCartaoDebito = nrCartaoDebito;
        this.nrCartaoCredito = nrCartaoCredito;
    }

    //Métodos

    public abstract void exibirConta();
    public abstract void sacarSaldo(double valor);
    public abstract void depositar(double valor);


    //Get and Set

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getInstituicao() {
        return instituicao;
    }

    public void setInstituicao(String instituicao) {
        this.instituicao = instituicao;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Usuario getDono() {
        return dono;
    }

    public void setDono(Usuario dono) {
        this.dono = dono;
    }

    public String getNrCartaoDebito() {
        return nrCartaoDebito;
    }

    public void setNrCartaoDebito(String nrCartaoDebito) {
        this.nrCartaoDebito = nrCartaoDebito;
    }

    public String getNrCartaoCredito() {
        return nrCartaoCredito;
    }

    public void setNrCartaoCredito(String nrCartaoCredito) {
        this.nrCartaoCredito = nrCartaoCredito;
    }
}
