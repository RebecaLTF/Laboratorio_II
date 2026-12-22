package lista_01.questao07;

public class CarteiraGamer {
    String jogador;
    int moedas; // int começa em 0 por padrão

    // Soma moedas ao saldo, mas só aceita valores positivos
    void ganharMoedas(int qtd){
        if (qtd > 0) {
            moedas += qtd;
        }
    }

    // Compra a skin só se o preço for válido e houver saldo suficiente.
    // Retorna true se a compra deu certo e false caso contrário.
    boolean comprarSkin(String nomeSkin, int preco){
        if (preco <= 0 || moedas < preco){
            return false;
        }
        moedas -= preco;
        return true;
    }

    // Mostra o nome do jogador e o saldo atual
    void exibirSaldo(){
        System.out.println("Jogador: " + jogador + " | Moedas: " + moedas);
    }
}
