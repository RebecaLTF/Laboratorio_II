package lista_01.questao11;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Zumbi> zumbis = new ArrayList<>(); // lista de zumbis

        // adição dos 6 zumbis na lista (um deles com tipo desconhecido)
        zumbis.add(new Zumbi("corredor"));
        zumbis.add(new Zumbi("tanque"));
        zumbis.add(new Zumbi("comum"));
        zumbis.add(new Zumbi("alienígena")); // vira "comum"
        zumbis.add(new Zumbi("tanque"));
        zumbis.add(new Zumbi("corredor"));

        // guarda o próprio zumbi mais rápido (e não só a velocidade)
        Zumbi maisRapido = zumbis.get(0);
        for (int i = 1; i < zumbis.size(); i++) {
            if (zumbis.get(i).velocidade > maisRapido.velocidade) {
                maisRapido = zumbis.get(i);
            }
        }

        for (Zumbi z : zumbis) {
            System.out.println("ID: " + z.id);
            System.out.println("TIPO: " + z.tipo);
            System.out.println("VIDA: " + z.vida);
            System.out.println("VELOCIDADE: " + z.velocidade + "\n");
        }

        // como é static, chama pela classe
        System.out.println("HORDA: " + Zumbi.tamanhoDaHorda());
        System.out.println("MAIS RÁPIDO: Zumbi #" + maisRapido.id + " (" + maisRapido.tipo
                + ", velocidade " + maisRapido.velocidade + ")");
    }
}
