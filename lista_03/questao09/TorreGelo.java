package lista_03.questao09;

public class TorreGelo extends Torre {
    //construtor
    public TorreGelo(String nome, int custo){
        super(nome, custo);
    }
    
    //métodos sobrescritos
    @Override
    public boolean acerta(Inimigo alvo){
        return true;
    }
    
    @Override
    public void atacar(Inimigo alvo){
        if(alvo.voa()){
            alvo.receberDano(10); //dobro em quem voa
        } else{
            alvo.receberDano(5);
        }
    }
}
