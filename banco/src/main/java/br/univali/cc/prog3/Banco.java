/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package br.univali.cc.prog3;
import java.util.Scanner;
/**
 *
 * @author kas21
 */
public class Banco {
    private String nome = "Banco Master";
    private int numero = 1;
    
    private int proximoNumeroConta = 1;
    
    private ContaCorrente[] contas = new ContaCorrente[100];
    private int totalContas = 0;
    
    public Banco(){
    }
    public Banco(String nome){
        this.nome = nome;
    }
    
    public Banco(String nome, int numero){
        this.nome = nome;
        this.numero = numero;
    }

    public String getNome(){
        return this.nome;
    }
    public int getNumero(){
        return this.numero;
    }
    
    public void start(){
        Scanner sc = new Scanner(System.in);
        String opcao = "";

        while (!opcao.equalsIgnoreCase("S")){
            System.out.printf("Bem vindo ao %d - %s!\n",this.getNumero(),this.getNome());
            System.out.println("[1] - CADASTRO DE CONTA");
            System.out.println("[2] - DEPOSITO");
            System.out.println("[3] - SAQUE");
            System.out.println("[4] - TRANSFERENCIA");
            System.out.println("[5] - EXTRATO");
            System.out.println("[6] - CHECAR CONTA");
            System.out.println("[S] - SAIR");
            opcao = sc.nextLine();

            switch (opcao){
                case "1":
                    System.out.print("\nSaldo inicial: ");
                    double saldo = sc.nextDouble();
                    sc.nextLine();
                    criarConta(saldo);
                    System.out.println("Conta criada!");
                    break;

                case "2":
                    System.out.print("\nNúmero da conta: ");
                    int contaDep = sc.nextInt();
                    System.out.print("\nValor: ");
                    double valDep = sc.nextDouble();
                    sc.nextLine();
                    depositarConta(contaDep, valDep);
                    break;

                case "3":
                    System.out.print("\nNúmero da conta: ");
                    int contaSac = sc.nextInt();
                    System.out.print("\nValor: ");
                    double valSac = sc.nextDouble();
                    sc.nextLine();
                    sacarConta(contaSac, valSac);
                    break;

                case "4":
                    System.out.print("\nConta origem: ");
                    int origem = sc.nextInt();
                    System.out.print("\nConta destino: ");
                    int destino = sc.nextInt();
                    System.out.print("\nValor: ");
                    double valTransf = sc.nextDouble();
                    sc.nextLine();
                    transferirConta(origem, destino, valTransf);
                    break;

                case "5":
                    System.out.print("\nNúmero da conta: ");
                    int contaExt = sc.nextInt();
                    sc.nextLine();
                    emitirExtrato(contaExt);
                    break;

                case "6":
                    System.out.print("\nNúmero da conta: ");
                    int contaNumero = sc.nextInt();
                    sc.nextLine();

                    checarConta(contaNumero);
                    break;
                    
                case "S":
                case "s":
                    System.out.println("Saindo...\n");
                    break;

                default:
                    System.out.println("Opção inválida.\n");
            }
        }
    }
    
    /**
     * Cria uma conta.
     */
    public void criarConta(double saldoInicial){
        if (totalContas >= contas.length){
            System.out.println("Limite de contas atingido!\n");
            return;
        }

        ContaCorrente conta = new ContaCorrente(proximoNumeroConta, saldoInicial);
        contas[totalContas] = conta;

        System.out.println("Conta criada com número: " + proximoNumeroConta + "\n");

        proximoNumeroConta++;
        totalContas++;
    }
    
    public void criarConta(boolean especial, double limite){
        if (totalContas >= contas.length){
            System.out.println("Limite de contas atingido!\n");
            return;
        }

        ContaCorrente conta = new ContaCorrente(proximoNumeroConta, especial, limite);
        contas[totalContas] = conta;

        System.out.println("Conta criada com número: " + proximoNumeroConta + "\n");

        proximoNumeroConta++;
        totalContas++;
    }
    
    /**
     * Deposita um valor em uma conta.
     */
    public void depositarConta(int numero, double valor){
        ContaCorrente conta = localizarConta(numero);
        if (conta != null){
           conta.depositar(valor);
        } else {
           System.out.println("Conta não encontrada.\n");
       }
    }        
    
    /**
     * Saca um valor de uma conta.
     */
    public void sacarConta(int numero, double valor){
        ContaCorrente conta = localizarConta(numero);
        if (conta != null){
           conta.sacar(valor);
        } else {
           System.out.println("Conta não encontrada.\n");
       }
    }
    
    /**
     * Transfere um valor de uma conta ara outra.
     */
    public void transferirConta(int contaOrigem, int contaDestino, double valor){
        if (contaOrigem == contaDestino){
            System.out.println("Não é possível transferir para a mesma conta.\n");
            return;
        }
        
        ContaCorrente origem = localizarConta(contaOrigem);
        ContaCorrente destino = localizarConta(contaDestino);

        if (origem == null || destino == null){
            System.out.println("Conta(s) não encontrada(s).\n\n");
            return;
        }

        boolean sacou = origem.sacar(valor);

        if (sacou){
            destino.depositar(valor);
            System.out.println("Transferência realizada com sucesso!\n");
        } else {
            System.out.println("Falha na transferência.\n");
        }
    }
    /**
     * Localiza uma conta.
     */
    private ContaCorrente localizarConta(int numero){
        for (int i = 0; i < totalContas; i++){
            if (contas[i].getNumeroConta() == numero){
                return contas[i];
            }
        }
        return null;
    }
 
    /**
     * Pra emitir um extrato.
     */
    public void emitirExtrato(int numero){
        ContaCorrente conta = localizarConta(numero);

        if (conta != null){
            System.out.println(conta.emitirExtrato());
        } else {
            System.out.println("Conta não encontrada.\n\n");
        }
    }
    
    public void checarConta(int numero){
        ContaCorrente conta = localizarConta(numero);
        if(conta != null){
            System.out.printf("\nNúmero: %d,\nSaldo: %f,\nLimite: %f,\nLimite Utilizado: %f.\n",conta.getNumeroConta(),conta.getSaldo(),conta.getLimite(),conta.getLimiteUtilizado());
        }else{
            System.out.println("Conta não encontrada.\n");
        }
    }

    private class ContaCorrente {
        private boolean especial;
        private double limite;
        private int numero;
        private double saldo;

        private double limiteUtilizado;
        
        private Movimentacoes[] movimentacoes = new Movimentacoes[100];
        private int totalMov = 0;

        /**
         * Construtor padrão.
         */
        private ContaCorrente(int numero, double saldoInicial){
            this.numero = numero;
            this.saldo = saldoInicial;
            this.especial = false;
            this.limite = 1000;
            this.limiteUtilizado = 0;
        }
        /**
         * Construtor para clientes especial (vem com limitie customizado).
         */
        private ContaCorrente(int numero, boolean especial, double limite){
            this.numero = numero;
            this.saldo = 0;
            this.especial = especial;
            this.limite = limite;
            this.limiteUtilizado = 0;
        }

        /**
         * Traz o numero da conta.
         */
        public int getNumeroConta(){
            return this.numero;
        }
        
        /**
         * Traz informações da conta a partir do seu número.
         */
        public ContaCorrente getConta(int numero){
            return this;
        }

        /**
         * Traz o saldo da conta.
         */
        public double getSaldo(){
            return this.saldo;
        }
        
        /**
         * Traz o limite da conta.
         */
        public double getLimite(){
            return this.limite;
        }
        
        /**
         * Traz o limite utilizado da conta.
         */
        public double getLimiteUtilizado(){
            return this.limiteUtilizado;
        }

        /**
         * Cria uma movimentacao na conta.
         */
        private void criarMovimentacao(String descricao, char tipo, double valor){
            if (totalMov >= movimentacoes.length){
                System.out.println("Limite de movimentações atingido!\n");
                return;
            }

            movimentacoes[totalMov] = new Movimentacoes(descricao, tipo, valor);
            totalMov++;
        }
        
        /**
        * Emite o extrato bancario de uma conta.
        */
        protected String emitirExtrato(){
           StringBuilder sb = new StringBuilder();

           sb.append("Extrato da conta ").append(numero).append("\n");

           for (int i = 0; i < totalMov; i++){
               Movimentacoes m = movimentacoes[i];
               sb.append(m.getDescricao())
                 .append(" | Tipo: ").append(m.getTipo())
                 .append(" | Valor: ").append(m.getValor())
                 .append("\n");
           }

           return sb.toString();
        }

        /**
         * Deposita um valor na conta.
         */    
        protected boolean depositar(double valor){
            if(valor <= 0){
                printFormattingError();
                return false;
            }

            char tipoTransacao = '?';
            
            // aqui calculamos o valor ao pagar o debito(limiteutilizado)
            double pago = Math.min(valor, this.limiteUtilizado);
            this.limiteUtilizado -= pago;
            
            // aqui pegamos o restante para colocar como saldo
            double restante = valor - pago;
            this.saldo +=restante;
            
            if(restante > 0){
                tipoTransacao = 'C';
            }else{
                tipoTransacao = 'D';
            }
            
            criarMovimentacao("Deposito de Dinheiro.",tipoTransacao,valor);
            System.out.printf("\nRecebidos R$%f, Depositado R$%f, Foram pagos R$%f de débitos.\n",valor,restante,pago);
            return true;    
        }

        /**
         * Execução de saque de um valor de uma conta.
         */
        protected boolean sacar(double valor){
            if(valor <= 0){
                printFormattingError();
                return false;
            }
            char tipoTransacao = '?';
            
            double disponivel = this.saldo + (this.limite - this.limiteUtilizado);
            if(valor > disponivel){
                System.out.println("Impossível sacar pois a conta estourou o limite utilizado.\n");
                return false;
            }
            
            double saldoUtilizado = Math.min(valor, this.saldo);
            this.saldo -= saldoUtilizado;
            
            double restante = valor - saldoUtilizado;
            this.limiteUtilizado += restante;
            if(restante > 0){
                tipoTransacao = 'C';
            }else{
                tipoTransacao = 'D';
            }
            criarMovimentacao("Saque de Dinheiro.",tipoTransacao,valor);
            System.out.printf("\nSacados R$%f! Sendo R$%f de saldo da conta e R$%f de limite.\n",valor,saldoUtilizado,restante);
            return true;
        }

        /**
         * Transfere um valor de uma conta para outra.
         */    
        protected boolean transferir(double valor, ContaCorrente destino){
            if (valor <= 0){
                printFormattingError();
                return false;
            }

            boolean sacou = this.sacar(valor);

            if (!sacou){
                return false;
            }

            destino.depositar(valor);

            criarMovimentacao("Transferência enviada", 'T', valor);
            destino.criarMovimentacao("Transferência recebida", 'T', valor);

            System.out.printf("Transferidos R$%.2f para conta %d\n", valor, destino.getNumeroConta());
            return true;
        }
        
        private class Movimentacoes{
            private String descricao;
            private char tipo;
            private double valor;
            
            private Movimentacoes(String descricao, char tipo, double valor){
                this.descricao = descricao;
                this.tipo = tipo;
                this.valor = valor;
            }
            
            public String getDescricao(){
                return this.descricao;
            }
            public char getTipo(){
                return this.tipo;
            }
            public double getValor(){
                return this.valor;
            }

            public String getMovimentacao(){
                String out = String.valueOf(System.out.printf("Descrição: %s, Tipo: %c, Valor: %f.",this.getDescricao(),this.getTipo(),this.getValor()));
                return out;
            }
        }
    }

    public void printFormattingError(){
        System.out.print("\nBad formatting! Tenha certeza de ser um valor numério válido!\n");
    }
}
