package br.com.fiap.fintech.view;
import java.util.Scanner;
import br.com.fiap.fintech.model.*;


public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //objetos
        Usuario usuario = new Usuario();
        ContaCorrente contaCorrente = new ContaCorrente();
        ContaInvestimento contaInvestimento = new ContaInvestimento();
        CartaoDebito cartaoDebito = new CartaoDebito();
        CartaoCredito cartaoCredito = new CartaoCredito();
        MetaFinanceira metaFinanceira = new MetaFinanceira();
        Endereco endereco = new Endereco();

        //Var
        int resposta;

        do {
            System.out.println("Escolha a opção desejada:\n1 - Login\n2 - Cadastro \n0 - Encerrar");
            resposta = sc.nextInt();
            sc.nextLine();

            switch (resposta){
                case 1:
                    System.out.println("Digite seu CPF: ");
                    String cpf = sc.nextLine();
                    System.out.println("Digite sua senha: ");
                    String senha = sc.nextLine();

                    if (usuario.login(cpf, senha)){
                        System.out.println("Bem-vindo "+usuario.getNome());
                        int opcao;
                        do {
                            System.out.println("Escolha uma opção:\n1 - Conta\n2 - Cartão \n3 - Meta\n0 - Sair do menu");
                            opcao = sc.nextInt();
                            sc.nextLine();

                            switch (opcao){

                                case 1:
                                    int opcaoConta;
                                    do {
                                        System.out.println("Escolha uma opção: \n1 - Cadastrar conta corrente \n2 - Cadastrar Conta de Investimentos\n3 - Exibir dados Conta corrente\n4 - Exibir Dados Conta de investimentos\n5 - Realizar depósito\n6 - Realizar saque\n7 - Sacar investimento(CI)\n8 - Investir(CI)\n0 - Sair do menu");
                                        opcaoConta = sc.nextInt();
                                        sc.nextLine();
                                        switch (opcaoConta) {
                                            case 1:

                                                System.out.println("Digite o nome da instituição da sua conta:");
                                                String instituicao = sc.nextLine();
                                                System.out.println("Digite o número da sua conta (apenas digitos): ");
                                                int numeroConta = sc.nextInt();
                                                sc.nextLine();
                                                System.out.println("Digite o saldo atual da conta:  ");
                                                double saldoConta = sc.nextDouble();
                                                System.out.println("Digite o limite de crédito da sua conta: ");
                                                double limiteConta = sc.nextDouble();

                                                contaCorrente.setDono(usuario);
                                                contaCorrente.setLimiteConta(limiteConta);
                                                contaCorrente.setSaldo(saldoConta);
                                                contaCorrente.setNumero(numeroConta);
                                                contaCorrente.setInstituicao(instituicao);
                                                usuario.setContaCorrente(numeroConta);


                                                System.out.println("Conta corrente criada com sucesso!");
                                                break;

                                            case 2:
                                                System.out.println("Digite o nome da instituição da sua conta:");
                                                instituicao = sc.nextLine();
                                                System.out.println("Digite o número da sua conta (apenas digitos): ");
                                                numeroConta = sc.nextInt();
                                                sc.nextLine();
                                                System.out.println("Digite o saldo atual da conta:  ");
                                                saldoConta = sc.nextDouble();
                                                System.out.println("Digite o valor investido através da conta de investimentos: ");
                                                double vlInvestido = sc.nextDouble();

                                                contaInvestimento.setSaldo(saldoConta);
                                                contaInvestimento.setValorInvestido(vlInvestido);
                                                contaInvestimento.setInstituicao(instituicao);
                                                contaInvestimento.setDono(usuario);
                                                contaInvestimento.setNumero(numeroConta);
                                                usuario.setNrcontaInvestimento(numeroConta);

                                                break;

                                            case 3:
                                                contaCorrente.exibirConta();
                                                break;

                                            case 4:
                                                contaInvestimento.exibirConta();
                                                break;

                                            case 5:
                                                System.out.println("Escolha em qual conta você deseja depositar:\n1 - Corrente\n2 - Investimento");
                                                int opcaoDeposito = sc.nextInt();
                                                sc.nextLine();
                                                if (opcaoDeposito==1){
                                                    System.out.println("Digite o valor que você deseja depositar: R$");
                                                    double valor = sc.nextDouble();
                                                    contaCorrente.depositar(valor);

                                                } else if (opcaoDeposito==2) {
                                                    System.out.println("Digite o valor que você deseja depositar: R$");
                                                    double valor = sc.nextDouble();
                                                    contaInvestimento.depositar(valor);
                                                }
                                                else{
                                                    System.out.println("Opção inválida");
                                                }
                                                break;
                                            case 6:
                                                System.out.println("Escolha de qual conta você deseja sacar:\n1 - Corrente\n2 - Investimento");
                                                int opcaoSaque = sc.nextInt();
                                                sc.nextLine();
                                                if (opcaoSaque==1){
                                                    System.out.println("Digite o valor que você deseja sacar: R$");
                                                    double valor = sc.nextDouble();
                                                    contaCorrente.sacarSaldo(valor);

                                                } else if (opcaoSaque==2) {
                                                    System.out.println("Digite o valor que você deseja sacar: R$");
                                                    double valor = sc.nextDouble();
                                                    contaInvestimento.sacarSaldo(valor);
                                                }
                                                else{
                                                    System.out.println("Opção inválida");
                                                }
                                                break;
                                            case 7:
                                                System.out.println("Digite o valor que você deseja sacar do investimento: R$");
                                                double valor = sc.nextDouble();
                                                sc.nextLine();
                                                contaInvestimento.SacarInvestimento(valor);
                                                break;
                                            case 8:
                                                System.out.println("Digite o valor que você deseja investir: R$");
                                                double vlInvestimento = sc.nextDouble();
                                                contaInvestimento.investir(vlInvestimento);
                                                break;
                                            case 0:
                                                System.out.println("Saindo do menu.....");
                                                break;
                                            default:
                                                System.out.println("Opção inválida!");
                                                break;
                                        }

                                    }while (opcaoConta!=0);
                                    break;
                                case 2:
                                    int opcaoCartao;
                                    do {
                                        System.out.println("Escolha uma opçao:\n 1 - Débito\n2 - Crédito \n0 - Sair do menu");
                                        opcaoCartao = sc.nextInt();
                                        sc.nextLine();
                                        if (opcaoCartao==1){
                                            int menuDebito;
                                            do {
                                                System.out.println("Escolha uma opção:\n1 - Cadastrar cartão de débito\n2 - realizar compra\n3 - Exibir cartâo\n0 - Sair do menu");
                                                 menuDebito = sc.nextInt();
                                                sc.nextLine();
                                                switch (menuDebito){
                                                    case 1:

                                                        System.out.println("digite o número do cartão: ");
                                                        String numero = sc.nextLine();
                                                        System.out.println("Digite o cvv do cartão: ");
                                                        String cvv = sc.nextLine();
                                                        System.out.println("Digite a senha do cartão (apenas digitos): ");
                                                        senha = sc.nextLine();
                                                        System.out.println("Digite a data de vencimento do cartão(dd/mm/yyyy): ");
                                                        String dataVencimento = sc.nextLine();
                                                        System.out.println("Digite o limite de gasto diario definido para o cartão: ");
                                                        double limiteDiario = sc.nextDouble();
                                                        System.out.println("Digite a taxa de saque do seu cartão(apenas números): ");
                                                        int taxaSaque = sc.nextInt();

                                                        cartaoDebito.setLimiteDiario(limiteDiario);
                                                        cartaoDebito.setCvv(cvv);
                                                        cartaoDebito.setNumero(numero);
                                                        cartaoDebito.setConta(contaCorrente);
                                                        cartaoDebito.setTaxaSaque(taxaSaque);
                                                        cartaoDebito.setDtValidade(dataVencimento);
                                                        cartaoDebito.setSenha(senha);

                                                        System.out.println("Cartão adicionado com sucesso");
                                                        contaCorrente.setNrCartaoDebito(numero);

                                                        break;

                                                    case 2 :
                                                        System.out.println("Digite o valor da compra que deseja fazer: ");
                                                        double vlCompra = sc.nextDouble();
                                                        cartaoDebito.compra(vlCompra);
                                                        break;
                                                    case 3:
                                                        cartaoDebito.exibirCartao();
                                                        break;
                                                    case 0:
                                                        System.out.println("Saindo do menu!");
                                                        break;
                                                    default:
                                                        System.out.println("Opção inválida, escolha novamente");
                                                        break;
                                                }

                                            }while (menuDebito!=0);
                                        }

                                        else if (opcaoCartao==2) {
                                            int menuCredito;
                                            do {
                                                System.out.println("Escolha uma opção:\n1 - Cadastrar cartão de crédito\n2 - Realizar Compra\n3 - Exibir cartão\n4 - Pagar Fatura\n0 - Sair do menu");
                                                menuCredito = sc.nextInt();
                                                sc.nextLine();
                                                switch (menuCredito){
                                                    case 1:
                                                        System.out.println("digite o número do cartão: ");
                                                        String numero = sc.nextLine();
                                                        System.out.println("Digite o cvv do cartão: ");
                                                        String cvv = sc.nextLine();
                                                        System.out.println("Digite a senha do cartão (apenas digitos): ");
                                                        senha = sc.nextLine();
                                                        System.out.println("Digite a data de vencimento do cartão(dd/mm/yyyy): ");
                                                        String dataVencimento = sc.nextLine();
                                                        System.out.println("Digite o limite do seu cartão: R$");
                                                        double limiteCartao = sc.nextDouble();
                                                        sc.nextLine();
                                                        System.out.println("Digite a data de fechamento da sua fatura(dd/mm//yyyy): ");
                                                        String dtFechamento = sc.nextLine();
                                                        System.out.println("Digite a data de vencimento da sua fatura(dd/mm/yyyy): ");
                                                        String dtVencimento = sc.nextLine();
                                                        System.out.println("Digite o valor atual da sua fatura: ");
                                                        double vlFatura = sc.nextDouble();


                                                        cartaoCredito.setDtFechamento(dtFechamento);
                                                        cartaoCredito.setDtVencimento(dtVencimento);
                                                        cartaoCredito.setLimite(limiteCartao);
                                                        cartaoCredito.setSenha(senha);
                                                        cartaoCredito.setValorFatura(vlFatura);
                                                        cartaoCredito.setConta(contaCorrente);
                                                        cartaoCredito.setDtValidade(dataVencimento);
                                                        cartaoCredito.setCvv(cvv);
                                                        cartaoCredito.setNumero(numero);
                                                        contaCorrente.setNrCartaoCredito(numero);

                                                        System.out.println("Cartão registrado com sucesso!");
                                                        break;
                                                    case 2:
                                                        System.out.println("Digite o valor da compra que deseja fazer: ");
                                                        double vlCompra = sc.nextDouble();
                                                        cartaoCredito.compra(vlCompra);
                                                        break;
                                                    case 3:
                                                        cartaoCredito.exibirCartao();
                                                        break;
                                                    case 4:
                                                        System.out.println("Digite o valor que deseja pagar da sua fatura: R$");
                                                        double vlPagamento = sc.nextDouble();
                                                        cartaoCredito.pagarFatura(vlPagamento);
                                                    case 0:
                                                        System.out.println("Saindo do menu...");
                                                    default:
                                                        System.out.println("Escolha uma opção valida!");
                                                        break;
                                                }

                                            }while (menuCredito!=0);
                                        }

                                    }while (opcaoCartao!=0);
                                    break;
                                case 3:
                                    int opcaoMeta;
                                    do {
                                        System.out.println("Escolha a opção desejada:\n1 - Criar meta\n2 - Verificar meta\n3 - Atualizar valor da meta atual\n0 - Sair do menu");
                                        opcaoMeta = sc.nextInt();
                                        sc.nextLine();
                                        switch (opcaoMeta){
                                            case 1:
                                                System.out.println("Qual é o nome da sua meta?");
                                                String nomeMeta = sc.nextLine();
                                                System.out.println("Qual é o valor da meta?");
                                                double vlMeta = sc.nextDouble();
                                                sc.nextLine();
                                                System.out.println("Qual é o valor atual da meta?");
                                                double vlAtual = sc.nextDouble();

                                                metaFinanceira.setDono(usuario);
                                                metaFinanceira.setValorMeta(vlMeta);
                                                metaFinanceira.setNome(nomeMeta);
                                                metaFinanceira.setValorAtual(vlAtual);

                                                break;
                                            case 2:
                                                metaFinanceira.getMeta();
                                                break;
                                            case 3:
                                                System.out.println("Digite o valor que você deseja somar no valor atual da meta: R$ ");
                                                double valor = sc.nextDouble();
                                                sc.nextLine();
                                                metaFinanceira.atualizarValor(valor);
                                                break;
                                            case 0:
                                                System.out.println("Saindo menu...");
                                                break;
                                            default:
                                                System.out.println("Escolha uma opção válida");
                                                break;
                                        }
                                    }while (opcaoMeta!=0);

                                    break;
                                case 4:
                                    int menuEndereco;
                                    do {
                                        System.out.println("Escolha uma opção\n1 - Cadastrar endereço\n2 - Exibir endereço ");
                                        menuEndereco = sc.nextInt();
                                        sc.nextLine();
                                        switch (menuEndereco){
                                            case 1:
                                                System.out.println("Digite o nome da rua:");
                                                String rua = sc.nextLine();
                                                System.out.println("Digite o nome da cidade:");
                                                String cidade = sc.nextLine();
                                                System.out.println("Digite o seu CEP");
                                                String cep = sc.nextLine();
                                                System.out.println("Digite o número da sua residência: ");
                                                String numero = sc.nextLine();

                                                endereco.setCep(cep);
                                                endereco.setCidade(cidade);
                                                endereco.setRua(rua);
                                                endereco.setNumero(numero);
                                                break;
                                            case 2:
                                                endereco.exibirEndereco();
                                                break;
                                            case 0:
                                                System.out.println("Saindo do menu...");
                                                break;
                                            default:
                                                System.out.println("Escolha uma opção válida");
                                                break;
                                        }

                                    }while (menuEndereco !=0);

                                    break;
                            }

                        }while (opcao !=0);

                    }
                    else {
                        System.out.println("Usuário ou senha incorretos, tente novamente");
                    }

                    break;

                case 2:
                    System.out.println("Digite seu nome: ");
                    String nome = sc.next();
                    System.out.println("Digite seu CPF: ");
                    cpf = sc.next();
                    System.out.println("Digite sua data de nascimento (dd/mm/yyyy): ");
                    String dataNascimento = sc.next();
                    System.out.println("Digite seu e-mail:");
                    String email = sc.next();
                    System.out.println("Digite sua senha: ");
                    senha = sc.next();

                    usuario.setCpf(cpf);
                    usuario.setNome(nome);
                    usuario.setEmail(email);
                    usuario.setSenha(senha);
                    usuario.setDtNascimento(dataNascimento);

                    break;
                case 0:
                    System.out.println("Encerrando sistema..");
                    break;

                default:
                    System.out.println("Resposta inválida, tente novamente!");
                    break;
            }
        }while (resposta !=0);
        sc.close();
    }
}
