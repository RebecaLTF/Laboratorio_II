package lista_03.questao07;

public class CriaturaPlanta extends Criatura {
    //construtor
    public CriaturaPlanta(String nome, int vida, int ataque){
        super(nome, vida, ataque);
    }
    
    //métodos sobrescritos
    @Override
    public String grito(){
        return getNome() + ": FRUUSH!";
    }
    
    @Override
    public int multiplicador(Criatura alvo){
        if(alvo instanceof CriaturaAgua){
            return 200;
        } else if(alvo instanceof CriaturaFogo){
            return 50;
        }
        return 100;
    }
}
