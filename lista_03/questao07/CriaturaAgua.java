package lista_03.questao07;

public class CriaturaAgua extends Criatura {
    //construtor
    public CriaturaAgua(String nome, int vida, int ataque){
        super(nome, vida, ataque);
    }
    
    //métodos sobrescritos
    @Override
    public String grito(){
        return getNome() + ": SPLASH!";
    }
    
    @Override
    public int multiplicador(Criatura alvo){
        if(alvo instanceof CriaturaFogo){
            return 200;
        } else if(alvo instanceof CriaturaPlanta){
            return 50;
        }
        return 100;
    }
}
