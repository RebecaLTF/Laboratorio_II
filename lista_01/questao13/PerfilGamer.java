package lista_01.questao13;

public class PerfilGamer {
    private String nickname;
    private String email;
    private int nivel;

    // construtor chama os setters: a validação vale também na criação
    public PerfilGamer(String nickname, String email, int nivel) {
        setNickname(nickname);
        setEmail(email);
        setNivel(nivel);
    }

    public String getNickname() {
        return nickname;
    }

    public String getEmail() {
        return email;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNickname(String nickname) {
        // uma mensagem para cada regra violada
        if (nickname == null || nickname.length() < 3 || nickname.length() > 16) {
            throw new IllegalArgumentException("Nickname deve ter entre 3 e 16 caracteres");
        }
        if (nickname.contains(" ")) {
            throw new IllegalArgumentException("Nickname não pode conter espaços");
        }
        this.nickname = nickname;
    }

    public void setEmail(String email) {
        // email == null também é inválido (com && ele passaria sem erro)
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("E-mail inválido: deve conter '@'");
        }
        this.email = email;
    }

    public void setNivel(int nivel) {
        if (nivel < 1 || nivel > 100) {
            throw new IllegalArgumentException("Nível deve estar entre 1 e 100 (recebido: " + nivel + ")");
        }
        this.nivel = nivel;
    }
}
