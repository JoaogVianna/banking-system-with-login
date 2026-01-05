// Classe de login do sistema
public class Usuario {

    private String username;
    private String senha;
    private int tentativas;
    private boolean bloqueado;

    public Usuario(String username, String senha) {
        this.username = username;
        this.senha = senha;
        this.tentativas = 0;
        this.bloqueado = false;
    }

    public boolean autenticar(String user, String pass) {
        if (bloqueado) {
            System.out.println("Usuário bloqueado!");
            return false;
        }

        if (username.equals(user) && senha.equals(pass)) {
            System.out.println("Login realizado com sucesso!");
            tentativas = 0;
            return true;
        } else {
            tentativas++;
            System.out.println("Usuário ou senha incorretos.");

            if (tentativas >= 3) {
                bloqueado = true;
                System.out.println("Usuário bloqueado!");
            }
            return false;
        }
    }


    public boolean isBloqueado() {
        return bloqueado;
    }
}
