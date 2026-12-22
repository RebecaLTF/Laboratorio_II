package lista_01.questao08;

public class Main {
    static void presentear(CarteiraGamer de, int qtd, CarteiraGamer para) {
        if (de.presentear(qtd, para)) {
            System.out.println("\n" + de.jogador + " presenteou " + para.jogador + " com " + qtd + " moedas");
        } else {
            System.out.println("\nNão foi possível: " + de.jogador + " não conseguiu presentear "
                    + para.jogador + " com " + qtd + " moedas");
        }
    }

    public static void main(String[] args) {
        // criação das 3 carteiras
        CarteiraGamer c1 = new CarteiraGamer("Rebeca", 700);
        CarteiraGamer c2 = new CarteiraGamer("Ester", 400);
        CarteiraGamer c3 = new CarteiraGamer("Nicollas", 110);

        // static se acessa pela classe, não por um objeto
        System.out.println("JOGADORES ONLINE: " + CarteiraGamer.jogadoresOnline);

        System.out.println("\n##### SALDOS INICIAIS #####");
        c1.exibirSaldo();
        c2.exibirSaldo();
        c3.exibirSaldo();

        System.out.println("\n##### TROCAS DE PRESENTES #####");
        presentear(c1, 250, c3);  // dá certo: 700 -> 450 | 110 -> 360
        presentear(c2, 100, c1);  // dá certo: 400 -> 300 | 450 -> 550
        presentear(c3, 900, c2);  // falha: saldo insuficiente

        System.out.println("\n##### SALDOS FINAIS #####");
        c1.exibirSaldo();
        c2.exibirSaldo();
        c3.exibirSaldo();
        System.out.println("\nJOGADORES ONLINE: " + CarteiraGamer.jogadoresOnline);
    }
}
