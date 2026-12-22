package lista_03.questao09;

public class Fase {
    private Torre[] torres;
    private Inimigo[] inimigos;
    
    //construtor
    public Fase(Torre[] torres, Inimigo[] inimigos){
        setTorres(torres);
        setInimigos(inimigos);
    }
    
    //setters
    public void setTorres(Torre[] torres){
        this.torres = torres;
    }
    
    public void setInimigos(Inimigo[] inimigos){
        this.inimigos = inimigos;
    }
    
    //getters
    public Torre[] getTorres(){
        return torres;
    }
    
    public Inimigo[] getInimigos(){
        return inimigos;
    }
    
    //métodos
    public void rodarOnda(int turnos){
        for(int t = 1; t <= turnos; t++){
            for(Torre torre : torres){
                //primeiro inimigo vivo que a torre consegue acertar
                for(Inimigo i : inimigos){
                    if(i.estaVivo() && torre.acerta(i)){
                        torre.atacar(i);
                        break;
                    }
                }
            }
        }
        
        int escaparam = 0;
        int moedas = 0;
        for(Inimigo i : inimigos){
            if(i.estaVivo()){
                escaparam++;
            } else{
                moedas += i.getRecompensa();
            }
        }
        System.out.println("Inimigos que escaparam: " + escaparam);
        System.out.println("Moedas ganhas: " + moedas);
    }
}
