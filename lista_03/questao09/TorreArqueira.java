package lista_03.questao09;

public class TorreArqueira extends Torre {
    //construtor
    public TorreArqueira(String nome, int custo){
        super(nome, custo);
    }
    
    //métodos sobrescritos
    @Override
    public boolean acerta(Inimigo alvo){
        return true; //acerta voadores e terrestres
    }
    
    @Override
    public void atacar(Inimigo alvo){
        alvo.receberDano(15);
    }
}
