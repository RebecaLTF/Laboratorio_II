package lista_01.questao09;

public class Main {
    // mostra o resultado de UM ataque (a ataca b)
    static void duelo(Carta a, Carta b) {
        System.out.println(a.nome + " ataca " + b.nome + ": " + (a.venceDuelo(b) ? "VENCE" : "não vence"));
    }

    public static void main(String[] args) {
        Carta carta1 = new Carta("Fênix Ardente", 7, 3, 5);
        Carta carta2 = new Carta("Rainha do Gelo", 6, 7, 6);
        Carta carta3 = new Carta("Dragão do Abismo", 10, 8, 10);

        // prints das descrições
        System.out.println(carta1.descricao());
        System.out.println(carta2.descricao());
        System.out.println(carta3.descricao());

        System.out.println("\n===== DUELOS =====");
        duelo(carta1, carta3);  // 7 > 8?  não vence
        duelo(carta3, carta1);  // 10 > 3? VENCE
        duelo(carta3, carta2);  // 10 > 7? VENCE
        duelo(carta2, carta3);  // 6 > 8?  não vence
        duelo(carta1, carta2);  // 7 > 7?  não vence (empate não conta)
        duelo(carta2, carta1);  // 6 > 3?  VENCE

        // Teste: new Carta() sem argumentos
        // Carta semArgumentos = new Carta();  // <- descomente para ver o erro de compilação

        /* Resposta: new Carta() não compila. Quando declaramos QUALQUER construtor, o Java
         * deixa de gerar o construtor padrão (sem argumentos). Como só existe o construtor
         * com 4 parâmetros, toda Carta precisa ser criada com nome, ataque, defesa e custoMana. */
    }
}
