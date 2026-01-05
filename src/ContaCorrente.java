// ContaCorrente herdando tudo da Conta
public class ContaCorrente extends Conta {

    // Taxa de saque
    private double taxaSaque;

    // Construtor
    public ContaCorrente(String titular) {
        super(titular); // chama o construtor da superclasse
        this.taxaSaque = 2.50;
    }

    // Sobrescreve o método sacar para descontar a taxa
    @Override
    public void sacar(double valor) {
        double valorTotal = valor + taxaSaque;

        // Verifica se tem saldo suficiente
        if (valor > 0 && valorTotal <= getSaldo()) {
            super.sacar(valorTotal); // usa método da superclasse
            System.out.println("Incluída taxa de R$ " + taxaSaque + " pelo saque.");
        } else {
            System.out.println("Saldo insuficiente para saque + taxa.");
        }
    }
}
