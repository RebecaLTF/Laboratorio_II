package lista_01.questao12;

public class Main {
    public static void main(String[] args) {
        CarteiraGamer carteira = new CarteiraGamer();
        carteira.setJogador("Rebeca");

        // ataque do hacker:
        // carteira.moedas = 999999;
        // erro de compilação: moedas has private access in CarteiraGamer

        System.out.println("--- Nome inválido ---");
        carteira.setJogador("");
        carteira.setJogador(null);
        System.out.println("Jogador continua: " + carteira.getJogador());

        System.out.println("\n--- Ganhos de moedas ---");
        carteira.ganharMoedas(100);  // ok
        carteira.ganharMoedas(500);  // ok (limite é "acima de 500")
        carteira.ganharMoedas(501);  // recusado
        carteira.ganharMoedas(-20);  // ignorado
        System.out.println("Saldo (getter): " + carteira.getMoedas()); // 600

        System.out.println("\n--- Compra e presente ---");
        System.out.println("Comprar skin de 250: " + carteira.comprarSkin("Dragão de Neon", 250));
        CarteiraGamer amiga = new CarteiraGamer();
        amiga.setJogador("Nicollas");
        System.out.println("Presentear 100: " + carteira.presentear(100, amiga));
        carteira.exibirSaldo();
        amiga.exibirSaldo();

        /* RESPOSTA: o atributo moedas é privado e só muda por métodos com regras
         * (ganharMoedas, comprarSkin e presentear). Um setMoedas() permitiria
         * definir qualquer valor de fora, como setMoedas(999999), reabrindo a
         * mesma brecha do hacker e ignorando as validações da classe. */
    }
}
