package br.com.fiap.fintech.model;


public class ContaInvestimento extends Conta {
    private double valorInvestido;

    //Construtor padrão
    public ContaInvestimento(){
        super();
    }
    //Construtor com parâmetros
    public ContaInvestimento(int numero, String instiuicao, double saldo, Usuario dono, String nrCartaoDebito,String nrCartaoCredito, double valorInvestido){
        super(numero, instiuicao, saldo, dono, nrCartaoDebito, nrCartaoCredito);
        this.valorInvestido = valorInvestido;
    }

    //Métodos
    public void exibirConta(){
        System.out.println("========CONTA DE INVSTIMENTO========");
        System.out.println("Instituição: "+getInstituicao());
        System.out.println("Número da conta: "+getNumero());
        System.out.println("Dono da conta: "+getDono().getNome());
        System.out.println("Valor investido: "+getValorInvestido());
        System.out.println("Saldo da conta: R$"+getSaldo());
        System.out.println("==============================\n");
    }

    public void investir(double valor){
        if(getSaldo()<valor){
            System.out.println("O valor que você deseja investir é maior que o saldo atual da sua conta!");
        }
        else {
            double resultado = getSaldo() - valor;
            setSaldo(resultado);
            System.out.println("Valor investido com sucesso !");
            System.out.println("Valor atual do investimento: "+getValorInvestido());
            setValorInvestido(getValorInvestido()+valor);
        }
    }

    public void depositar(double valor){
        if (valor>0) {
            double resultado = getSaldo() + valor;
            setSaldo(resultado);
            System.out.println("Valor depositado com sucesso!");
            System.out.println("Saldo atual da conta: R$" + getSaldo());
        }
        else {
            System.out.println("Você precisa depositar um valor maior que zero !");
        }
    }

    public void sacarSaldo(double valor){
        if (getSaldo()>=valor){
            System.out.println("Você sacou R$"+valor+" da sua conta");
            setSaldo(getSaldo()-valor);
        }
        else {
            System.out.println("O valor que você deseja sacar é maior que o saldo da conta!");
        }
    }

    public void SacarInvestimento(double valor){
        if (getValorInvestido()<valor){
            System.out.println("O valor que você está tentado sacar é maior que o valor atual do investimento!");
            System.out.println("Valor atual do investimento: R$"+getValorInvestido());
        }
        else {
            double resultado = getValorInvestido()- valor;
            System.out.println("Você sacou: R$"+ valor +" do seu investimento!");
            setValorInvestido(resultado);
            setSaldo((getSaldo()+valor));

        }
    }

    //get and set

    public double getValorInvestido() {
        return valorInvestido;
    }

    public void setValorInvestido(double valorInvestido) {
        this.valorInvestido = valorInvestido;
    }
}
