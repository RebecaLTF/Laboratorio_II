package lista_01.questao07;

public class Main {
    public static void main(String[] args){
        CarteiraGamer carteira = new CarteiraGamer();
        carteira.jogador = "Kael";

        // Saldo inicial: ninguém atribuiu moedas, então começa em 0
        System.out.println("--- Saldo inicial ---");
        carteira.exibirSaldo();

        // As 3 partidas vencidas (100 moedas cada), com o saldo após cada uma
        System.out.println("\n--- Partidas vencidas ---");
        for (int i = 1; i <= 3; i++) {
            carteira.ganharMoedas(100);
            System.out.println("Partida " + i + " vencida: +100 moedas");
            carteira.exibirSaldo();
        }

        // Teste de valor inválido: ganho negativo deve ser ignorado
        System.out.println("\n--- Teste: ganho negativo (-50) ---");
        carteira.ganharMoedas(-50);
        carteira.exibirSaldo();

        // Primeira compra: 250 moedas, saldo é 300, então deve dar certo
        System.out.println("\n--- Compra 1: Dragão de Neon (250) ---");
        if (carteira.comprarSkin("Dragão de Neon", 250)) {
            System.out.println("Compra realizada com sucesso!");
        } else {
            System.out.println("Não foi possível realizar a compra!");
        }
        carteira.exibirSaldo();

        // Segunda compra: 1000 moedas, saldo é 50, então deve ser recusada
        System.out.println("\n--- Compra 2: Lenda Dourada (1000) ---");
        if (carteira.comprarSkin("Lenda Dourada", 1000)) {
            System.out.println("Compra realizada com sucesso!");
        } else {
            System.out.println("Não foi possível realizar a compra (saldo insuficiente)!");
        }
        carteira.exibirSaldo();
    }
}
