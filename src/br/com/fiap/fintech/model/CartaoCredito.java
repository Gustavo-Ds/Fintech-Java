package br.com.fiap.fintech.model;


public class CartaoCredito extends Cartao {
    private double limite;
    private double valorFatura;
    private String dtFechamento;
    private String dtVencimento;

    public CartaoCredito(){
        super();
    }

    public CartaoCredito(String dtValidade, String senha, String numero, String cvv,  ContaCorrente conta, double limite, double valorFatura, String dtFechamento, String dtVencimento){
        super(dtValidade, numero, cvv, conta, senha);
        this.limite = limite;
        this.valorFatura = valorFatura;
        this.dtFechamento = dtFechamento;
        this.dtVencimento = dtVencimento;
    }

    public void pagarFatura(double valorPago){
        if (valorPago<valorFatura){
            System.out.println("Você pagou "+valorPago+" da sua fatura de "+valorFatura);
            valorFatura -= valorPago;
            System.out.println("O valor atual da sua fatura é de " + valorFatura);
        }
        else if (valorPago==valorFatura) {
            System.out.println("Você pagou sua fatura integralmente !");
            valorFatura-=valorPago;
        }
        else{
            System.out.println("O valor que você deseja pagar é maior que a fatura atual.");
        }
    }

    @Override
    public void exibirCartao(){
        System.out.println("Instituição: "+getConta().getInstituicao());
        System.out.println("Conta: "+getConta().getNumero());
        System.out.println("Número cartão: "+getNumero());
        System.out.println("CVV: "+getCvv());
        System.out.println("Senha: "+getSenha());
        System.out.println("Limite: "+getLimite());
        System.out.println("Data de fechamento: "+getDtFechamento());
        System.out.println("Data de vencimento: "+getDtVencimento());
    }
    @Override
    public void compra(double valorCompra){
        if (valorCompra>(limite-valorFatura)){
            System.out.println("Você não possui limite suficiente para essa compra.");
        }
        else{
            System.out.println("Compra realizada com sucesso!");
            valorFatura += valorCompra;
        }
    }

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    public double getValorFatura() {
        return valorFatura;
    }

    public void setValorFatura(double valorFatura) {
        this.valorFatura = valorFatura;
    }

    public String getDtFechamento() {
        return dtFechamento;
    }

    public void setDtFechamento(String dtFechamento) {
        this.dtFechamento = dtFechamento;
    }

    public String getDtVencimento() {
        return dtVencimento;
    }

    public void setDtVencimento(String dtVencimento) {
        this.dtVencimento = dtVencimento;
    }
}
