package lista_03.questao09;

public class TorreCanhao extends Torre {
    //construtor
    public TorreCanhao(String nome, int custo){
        super(nome, custo);
    }
    
    //métodos sobrescritos
    @Override
    public boolean acerta(Inimigo alvo){
        return !alvo.voa(); //não acerta quem voa
    }
    
    @Override
    public void atacar(Inimigo alvo){
        if(!alvo.voa()){
            alvo.receberDano(40);
        }
    }
}
