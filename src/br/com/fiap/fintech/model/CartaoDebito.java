package br.com.fiap.fintech.model;


public class CartaoDebito extends Cartao{
    private int taxaSaque;
    private  double limiteDiario;

    public CartaoDebito(){
        super();
    }

    public CartaoDebito(String dtValidade,String senha, String numero, String cvv, ContaCorrente conta, int taxaSaque, double limiteDiario){
        super(dtValidade, numero, cvv, conta, senha);
        this.limiteDiario = limiteDiario;
        this.taxaSaque = taxaSaque;
    }

    @Override
    public  void exibirCartao(){
        System.out.println("Instituição: "+getConta().getInstituicao());
        System.out.println("Conta: "+getConta().getNumero());
        System.out.println("Número cartão: "+getNumero());
        System.out.println("CVV: "+getCvv());
        System.out.println("Senha: "+getSenha());
        System.out.println("Taxa de saque: "+getTaxaSaque());
        System.out.println("Limite diário: "+getLimiteDiario());
    }

    @Override
    public void compra(double valorCompra){
        if (valorCompra>=getConta().getSaldo()&&valorCompra!=0){
            System.out.println("Saldo insuficiente! ou valor nulo!");
        }
        else{
            System.out.println("Compra realizada com sucesso!");
            double debito = getConta().getSaldo();
            debito-=valorCompra;
            getConta().setSaldo(debito);
            System.out.println("Saldo atual da sua conta: R$"+getConta().getSaldo());
        }
    }


    public int getTaxaSaque() {
        return taxaSaque;
    }

    public void setTaxaSaque(int taxaSaque) {
        this.taxaSaque = taxaSaque;
    }

    public double getLimiteDiario() {
        return limiteDiario;
    }

    public void setLimiteDiario(double limiteDiario) {
        this.limiteDiario = limiteDiario;
    }
}


