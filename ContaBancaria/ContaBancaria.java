public class ContaBancaria {
    private String nomeCliente;
    private String cpf;
    private String nomeBanco;
    private String agencia;
    private String numeroConta;
    private double saldo;

    // Construtor
    public ContaBancaria(String nomeCliente, String cpf, String nomeBanco, String agencia, String numeroConta) {
        this.nomeCliente = nomeCliente;
        this.cpf = cpf;
        this.nomeBanco = nomeBanco;
        this.agencia = agencia;
        this.numeroConta = numeroConta;
        this.saldo = 500.00; // Começa com R$ 500,00 conforme enunciado
    }

    // Método Sacar
    public void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            this.saldo -= valor;
            System.out.println("Saque de R$ " + String.format("%.2f", valor) + " realizado com sucesso!");
        } else if (valor > saldo) {
            System.out.println("Erro: Saldo insuficiente para realizar o saque de R$ " + String.format("%.2f", valor) + ".");
        } else {
            System.out.println("Erro: Valor de saque inválido.");
        }
    }

    // Getters para exibição de dados
    public String getNomeCliente() { return nomeCliente; }
    public String getCpf() { return cpf; }
    public String getNomeBanco() { return nomeBanco; }
    public String getAgencia() { return agencia; }
    public String getNumeroConta() { return numeroConta; }
    public double getSaldo() { return saldo; }
}
