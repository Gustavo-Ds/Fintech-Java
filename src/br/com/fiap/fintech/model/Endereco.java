package br.com.fiap.fintech.model;

public class Endereco {
    //Atributos
    private String rua;
    private String numero;
    private String cidade;
    private String cep;

    //Construtor sem parâmetros
    public Endereco(){
    }
    //Construtor com parâmetros
    public Endereco(String rua, String numero, String cidade,String cep){
        this.rua=rua;
        this.numero=numero;
        this.cidade=cidade;
        this.cep=cep;
    }
    //Métodos
    public void exibirEndereco(){
        System.out.println("Rua: "+getRua()+" Número: "+getNumero()+" Cidade: "+getCidade()+" CEP: "+getCep());
    }

    //Get and Set

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }
}

