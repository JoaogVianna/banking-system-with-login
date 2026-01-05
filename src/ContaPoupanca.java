// contaPoupança herdando tudo da conta
public class ContaPoupanca  extends Conta{

    // taxa juros em %
    private double taxaJuros;

    //Construtor
    public ContaPoupanca(String titular){
        super(titular); // construtor superclasse
        this.taxaJuros = 1.0; //1% mes
    }

    // método único render o juros sobre o saldo
    public void renderJuros(){
        double juros = getSaldo() * (taxaJuros / 100);
        depositar(juros); // método depositar da superClase
        System.out.println("R$"  + juros +   "de juros adicionados á conta");
    }
    // saque igual a superClasse
}