public class ContaBancaria {
    private String titular;
    private int numeroConta;
    private double saldo;

    // Construtor
    public ContaBancaria(String titular, int numeroConta, double saldoInicial) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = saldoInicial;
    }

    // Métodos de acesso (get/set)
    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }

    // Método para exibir saldo
    public void exibirSaldo() {
        System.out.printf("Saldo atual: R$ %.2f%n", saldo);
    }

    // Método para depositar dinheiro
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.printf("Depósito de R$ %.2f realizado com sucesso.%n", valor);
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    // Método para sacar dinheiro
    public boolean sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.printf("Saque de R$ %.2f realizado com sucesso.%n", valor);
            return true;
        } else {
            System.out.println("Saldo insuficiente ou valor inválido para saque.");
            return false;
        }
    }

    // Exemplo de uso em main()
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria("Ana Silva", 12345, 500.00);
        ContaBancaria conta2 = new ContaBancaria("Bruno Souza", 67890, 1000.00);

        System.out.println("Conta 1:");
        conta1.exibirSaldo();
        conta1.depositar(150.00);
        conta1.sacar(200.00);
        conta1.exibirSaldo();

        System.out.println();

        System.out.println("Conta 2:");
        conta2.exibirSaldo();
        boolean sucesso = conta2.sacar(1200.00);
        System.out.println("Tentativa de saque em conta 2: " + (sucesso ? "sucesso" : "falha"));
        conta2.exibirSaldo();
    }
}