package lista_03.questao09;

public class Morcego extends Inimigo {
    //construtor
    public Morcego(String nome){
        super(nome, 40, 15);
    }
    
    //método sobrescrito
    @Override
    public boolean voa(){
        return true;
    }
}
