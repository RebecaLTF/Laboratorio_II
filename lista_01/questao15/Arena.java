package lista_01.questao15;

public class Arena {
    private Lutador[] lutadores;

    public Arena(Lutador[] lutadores){
        if(lutadores == null || lutadores.length != 4){
            throw new IllegalArgumentException("O torneio precisa de exatamente 4 lutadores");
        }
        this.lutadores = lutadores;
    }

    // um turno de um lutador: toma poção se estiver com menos de 30% de vida, senão ataca
    private void jogarTurno(Lutador atual, Lutador alvo, int turno){
        if(atual.getVida() < (0.30 * atual.getVidaMaxima()) && atual.getPocoes() > 0){
            atual.tomarPocao();
            System.out.println("Turno " + turno + ": " + atual.getNome() + " toma poção (+30) "
                + atual.getNome() + ": " + atual.getVida() + "/" + atual.getVidaMaxima());
        }else{
            atual.atacar(alvo);
            System.out.println("Turno " + turno + ": " + atual.getNome() + " acerta " + alvo.getNome()
                + (atual.isUltimoCritico() ? " com CRÍTICO!" : "") + " (−" + atual.getUltimoDano() + ") "
                + alvo.getNome() + ": " + alvo.getVida() + "/" + alvo.getVidaMaxima());
        }
    }

    //métodos
    public Lutador duelo(Lutador a, Lutador b){
        System.out.println("\n--- " + a.getNome() + " x " + b.getNome() + " ---");
        int turno = 0;
        while(a.estaVivo() && b.estaVivo()){ //continua enquanto os 2 estiverem vivos
            turno++;
            jogarTurno(a, b, turno);

            if(b.estaVivo()){
                turno++;
                jogarTurno(b, a, turno);
            }
        }

        //retorna o vencedor do duelo
        Lutador vencedor = a.estaVivo() ? a : b;
        System.out.println(">>> " + vencedor.getNome() + " vence o duelo!");
        return vencedor;
    }

    public Lutador torneio(){
        for(Lutador l : lutadores){
            l.restaurar(); //todos começam com vida cheia e 2 poções
        }

        System.out.println("===== SEMIFINAL 1 =====");
        Lutador finalista1 = duelo(lutadores[0], lutadores[1]);
        finalista1.restaurar(); //quem avança recupera vida e poções

        System.out.println("\n===== SEMIFINAL 2 =====");
        Lutador finalista2 = duelo(lutadores[2], lutadores[3]);
        finalista2.restaurar();

        System.out.println("\n===== FINAL =====");
        return duelo(finalista1, finalista2);
    }
}
