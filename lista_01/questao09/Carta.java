package lista_01.questao09;

public class Carta {
    String nome;
    int ataque, defesa, custoMana;

    // construtor
    public Carta(String nome, int ataque, int defesa, int custoMana) {
        this.nome = nome;
        this.ataque = ataque;
        this.defesa = defesa;
        this.custoMana = custoMana;
    }

    // métodos
    String descricao() {
        return nome + " [ATK " + ataque + " / DEF " + defesa + "] – custa " + custoMana + " de mana";
    }

    // retorna true se o ataque desta carta for MAIOR que a defesa da carta do parâmetro
    boolean venceDuelo(Carta outra) {
        return ataque > outra.defesa;
    }
}
