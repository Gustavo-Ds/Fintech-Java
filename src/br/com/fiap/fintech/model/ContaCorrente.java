package br.com.fiap.fintech.model;


public class ContaCorrente extends Conta{
    private double limiteConta;

    //Construtor sem parâmetros

    public ContaCorrente(){
        super();
    }
    //Construtor com Parâmetros

    public ContaCorrente(int numero, String instituicao, double saldo, Usuario dono, String nrCartaoDebito, String nrCartaoCredito, double limiteConta){
        super(numero, instituicao, saldo, dono, nrCartaoDebito, nrCartaoCredito );
        this.limiteConta = limiteConta;
    }

    //Métodos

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
        if (getSaldo()>=valor && valor!=0){
            System.out.println("Você sacou R$"+valor+" da sua conta");
            setSaldo(getSaldo()-valor);
        }
        else {
            System.out.println("O valor que você deseja sacar é maior que o saldo da conta, ou nulo!");
        }
    }

    public void exibirConta(){
        System.out.println("========CONTA CORRENTE========");
        System.out.println("Instituição: "+getInstituicao());
        System.out.println("Número da conta: "+getNumero());
        System.out.println("Dono da conta: "+getDono().getNome());
        System.out.println("Limite da conta: R$"+getLimiteConta());
        System.out.println("Saldo da conta: R$"+getSaldo());
        System.out.println("==============================\n");
    }


    //Get and Set

    public double getLimiteConta() {
        return limiteConta;
    }

    public void setLimiteConta(double limiteConta) {
        this.limiteConta = limiteConta;
    }


}
