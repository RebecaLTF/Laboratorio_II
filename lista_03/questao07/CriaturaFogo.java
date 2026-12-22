package lista_03.questao07;

public class CriaturaFogo extends Criatura {
    //construtor
    public CriaturaFogo(String nome, int vida, int ataque){
        super(nome, vida, ataque);
    }
    
    //métodos sobrescritos
    @Override
    public String grito(){
        return getNome() + ": FWOOOSH!";
    }
    
    @Override
    public int multiplicador(Criatura alvo){
        if(alvo instanceof CriaturaPlanta){
            return 200;
        } else if(alvo instanceof CriaturaAgua){
            return 50;
        }
        return 100;
    }
}
