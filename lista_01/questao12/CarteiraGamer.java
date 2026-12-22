package lista_01.questao12;

public class CarteiraGamer {
    private String jogador;
    private int moedas;

    // getters: leitura permitida
    public String getJogador() {
        return jogador;
    }

    public int getMoedas() {
        return moedas;
    }

    // setter com validação: rejeita nome nulo, vazio ou só com espaços
    public void setJogador(String jogador) {
        if (jogador == null || jogador.trim().isEmpty()) {
            System.out.println("Nome inválido! O nome do jogador não foi alterado.");
            return;
        }
        this.jogador = jogador;
    }

    // NÃO existe setMoedas: o saldo só muda pelos métodos abaixo

    // só aceita ganhos positivos de até 500 por partida
    public void ganharMoedas(int qtd) {
        if (qtd > 500) {
            System.out.println("Atividade suspeita detectada!");
        } else if (qtd > 0) {
            moedas += qtd;
        }
    }

    public boolean comprarSkin(String nomeSkin, int preco) {
        if (preco <= 0 || moedas < preco) {
            return false;
        }
        moedas -= preco;
        return true;
    }

    // dentro da classe, o acesso a amigo.moedas (private) é permitido
    public boolean presentear(int qtd, CarteiraGamer amigo) {
        if (amigo != null && qtd > 0 && qtd <= moedas) {
            amigo.moedas += qtd;
            moedas -= qtd;
            return true;
        }
        return false;
    }

    public void exibirSaldo() {
        System.out.println("Jogador: " + jogador + " | Moedas: " + moedas);
    }
}
