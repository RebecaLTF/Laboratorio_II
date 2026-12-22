package lista_01.questao08;

public class CarteiraGamer {
    String jogador;
    int moedas;
    static int jogadoresOnline; // pertence à classe: uma única cópia para todas as carteiras

    // Cada carteira criada incrementa o contador automaticamente
    public CarteiraGamer(String jogador, int moedas) {
        this.jogador = jogador;
        this.moedas = moedas;
        jogadoresOnline++;
    }

    // Só aceita quantidades positivas
    void ganharMoedas(int qtd) {
        if (qtd > 0) {
            moedas += qtd;
        }
    }

    // Só compra se o preço for válido e houver saldo suficiente
    boolean comprarSkin(String nomeSkin, int preco) {
        if (preco <= 0 || moedas < preco) {
            return false;
        }
        moedas -= preco;
        return true;
    }

    void exibirSaldo() {
        System.out.println("\n==== SALDO ====");
        System.out.println("Jogador: " + jogador);
        System.out.println("Saldo: " + moedas);
    }

    // Transfere moedas para o amigo, apenas se o remetente tiver saldo
    boolean presentear(int qtd, CarteiraGamer amigo) {
        if (amigo != null && qtd > 0 && qtd <= moedas) {
            amigo.moedas += qtd;
            moedas -= qtd;
            return true;
        }
        return false;
    }
}
