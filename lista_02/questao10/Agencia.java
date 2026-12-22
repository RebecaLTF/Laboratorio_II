package lista_02.questao10;

import java.util.Arrays;
import java.util.Random;

public class Agencia {
    private Agente[] agentes = new Agente[0];
    private Random sorteio = new Random();
    
    //getter
    public Agente[] getAgentes(){
        return agentes;
    }
    
    //métodos
    public void cadastrar(Agente a){
        agentes = Arrays.copyOf(agentes, agentes.length + 1); //aumenta o array em 1
        agentes[agentes.length - 1] = a;
    }
    
    public Agente escolherAgente(Missao m){
        if(agentes.length == 0){
            return null;
        }
        Agente melhor = agentes[0];
        for(Agente a : agentes){
            if(a.chanceDeSucesso(m) > melhor.chanceDeSucesso(m)){
                melhor = a;
            }
        }
        return melhor;
    }
    
    public void executar(Missao m){
        Agente a = escolherAgente(m);
        if(a == null){
            System.out.println("Nenhum agente cadastrado!");
            return;
        }
        
        double chance = a.chanceDeSucesso(m); //calculado antes de gastar o disfarce
        boolean sucesso = sorteio.nextDouble() < chance;
        
        //o mestre do disfarce gasta um disfarce a cada missão de infiltração
        if(a instanceof MestreDoDisfarce && m.getTipo().equals("infiltracao")){
            MestreDoDisfarce mestre = (MestreDoDisfarce) a;
            mestre.usarDisfarce();
        }
        
        if(sucesso){
            a.concluirMissao();
        }
        
        System.out.printf("Missão %s (%s, dif. %d): agente %s, chance %.0f%% - %s%n",
            m.getNome(), m.getTipo(), m.getDificuldade(), a.getCodinome(),
            chance * 100, sucesso ? "SUCESSO" : "FALHA");
    }
    
    public void imprimirRanking(){
        Agente[] ranking = Arrays.copyOf(agentes, agentes.length);
        
        //ordena do maior para o menor número de missões concluídas
        for(int i = 0; i < ranking.length - 1; i++){
            for(int j = 0; j < ranking.length - 1 - i; j++){
                if(ranking[j].getMissoesConcluidas() < ranking[j + 1].getMissoesConcluidas()){
                    Agente temp = ranking[j];
                    ranking[j] = ranking[j + 1];
                    ranking[j + 1] = temp;
                }
            }
        }
        
        System.out.println("\n=== RANKING ===");
        for(int i = 0; i < ranking.length; i++){
            System.out.println((i + 1) + "º " + ranking[i].getCodinome() + " (id " + ranking[i].getId()
                + ") - " + ranking[i].getMissoesConcluidas() + " missões");
        }
    }
}
