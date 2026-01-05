import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // === LOGIN ===
        Usuario usuario = new Usuario("user", "1234");
        System.out.println("=== SISTEMA BANCÁRIO ===");

        boolean logado = false;
        while (!logado && !usuario.isBloqueado()) {  // método existe agora
            System.out.print("Usuário: ");
            String user = scanner.nextLine();
            System.out.print("Senha: ");
            String pass = scanner.nextLine();

            logado = usuario.autenticar(user, pass);
        }

        if (usuario.isBloqueado()) {
            System.out.println("Acesso bloqueado. Encerrando...");
            scanner.close();
            return;
        }

        // === ESCOLHA DA CONTA ===
        System.out.println("\nEscolha o tipo de conta:");
        System.out.println("1 - Conta Corrente");
        System.out.println("2 - Conta Poupança");
        System.out.print("Opção: ");
        int tipo = scanner.nextInt();
        scanner.nextLine(); // limpar buffer

        Conta conta;
        System.out.print("Digite o nome do titular: ");
        String titular = scanner.nextLine();

        if (tipo == 1) {
            conta = new ContaCorrente(titular);
        } else {
            conta = new ContaPoupanca(titular);
        }

        // === MENU PRINCIPAL ===
        int opcao;
        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Ver saldo");
            if (conta instanceof ContaPoupanca) {
                System.out.println("4 - Render juros");
            }
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Valor para depositar: ");
                    double dep = scanner.nextDouble();
                    conta.depositar(dep);
                    break;
                case 2:
                    System.out.print("Valor para sacar: ");
                    double sac = scanner.nextDouble();
                    conta.sacar(sac);
                    break;
                case 3:
                    conta.mostrarSaldo();
                    break;
                case 4:
                    if (conta instanceof ContaPoupanca) {
                        ((ContaPoupanca) conta).renderJuros();
                    } else {
                        System.out.println("Opção inválida!");
                    }
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
