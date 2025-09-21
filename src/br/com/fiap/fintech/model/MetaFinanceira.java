package br.com.fiap.fintech.model;

public class MetaFinanceira {
    private String nome;
    private double valorMeta;
    private Usuario dono;
    private double valorAtual;

    //Construtor sem parâmetros
    public MetaFinanceira(){
    }

    //Construtor com parâmetros
    public MetaFinanceira(String nome, double valorMeta, double valorAtual){
        this.nome=nome;
        this.valorMeta=valorMeta;
        this.valorAtual=valorAtual;
    }

    //Métodos
    public void atualizarValor(double valorMeta){
        valorAtual+=valorMeta;
        System.out.println("O valor atual da meta é: R$"+this.getValorAtual());
    }
    public void getMeta(){
        if(valorAtual>=valorMeta){
            System.out.println("Parábens, você atingiu o valor da sua meta"+this.getNome());
        }
        else {
            System.out.println("O valor da meta é: "+this.getValorMeta()+" Você possui "+this.getValorAtual());
        }
    }

    //Get and Set

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getValorMeta() {
        return valorMeta;
    }

    public void setValorMeta(double valorMeta) {
        this.valorMeta = valorMeta;
    }


    public Usuario getDono() {
        return dono;
    }

    public void setDono(Usuario dono) {
        this.dono = dono;
    }

    public double getValorAtual() {
        return valorAtual;
    }

    public void setValorAtual(double valorAtual) {
        this.valorAtual = valorAtual;
    }
}
