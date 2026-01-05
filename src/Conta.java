// classe base de todas as contas
public class Conta {

     //Titular da conta
    private String titular;
    private double saldo;

    // construtor: cria a conta com titular e saldo 0
    public Conta(String titular) {
        this.titular = titular;
        this.saldo = 0;
    }

    // Método para depositar dinheiro
    public void depositar(double valor){
        if (valor > 0){
            saldo += valor; // adiciona o dindin
            System.out.println("Depositado de R$ " + valor + "realizado!");
        } else  {
            System.out.println("Valor invalido para deposito ");
        }
    }

    // metodo para sacar dinheiro
    public void sacar(double valor){
        if (valor > 0 && valor <= saldo){
            saldo -= valor; // tira dindin
            System.out.println("Saque de R$ " + valor + "realizado!");
        } else   {
            System.out.println("saldo insuficiente ou valor invalido");
        }
    }
        // metodo mostar o saldo
    public void mostrarSaldo(){
            System.out.println("Titular: " + titular);
            System.out.println("Saldo atual: R$ " + saldo);
    }

    // getter do saldo
    public double getSaldo(){
        return saldo;
    }

    public String getTitular() {
        return titular;

    }

}