package lista_01.questao13;

public class Main {
    // tenta criar um perfil e mostra o resultado, evitando repetir try/catch
    static void tentarCriar(String nickname, String email, int nivel) {
        try {
            PerfilGamer p = new PerfilGamer(nickname, email, nivel);
            System.out.println("Perfil criado: " + p.getNickname() + " | " + p.getEmail()
                    + " | nível " + p.getNivel());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // válido
        tentarCriar("rebecaT", "aleatorio123@gmail.com", 10);

        // inválidos (cada um quebra uma regra diferente)
        tentarCriar("Xx Pro Player xX", "pro@gmail.com", 10);   // espaços (16 caracteres)
        tentarCriar("ab", "email2@gmail.com", 5);               // nickname curto demais
        tentarCriar("Rebeca2", "rebeca123gmail.com", 5);        // e-mail sem @
        tentarCriar("Rebeca2", "rebeca123@gmail.com", 101);     // nível fora do intervalo
        tentarCriar("Rebeca2", null, 5);                        // e-mail nulo
    }
}
