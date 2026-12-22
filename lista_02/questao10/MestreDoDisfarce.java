package lista_02.questao10;

public class MestreDoDisfarce extends Agente {
    private int disfarcesDisponiveis;
    
    //construtor
    public MestreDoDisfarce(String codinome, int nivelAcesso, int disfarcesDisponiveis){
        super(codinome, nivelAcesso);
        setDisfarcesDisponiveis(disfarcesDisponiveis);
    }
    
    //setter
    public void setDisfarcesDisponiveis(int disfarcesDisponiveis){
        if(disfarcesDisponiveis < 0){
            throw new IllegalArgumentException("Os disfarces não podem ser negativos");
        }
        this.disfarcesDisponiveis = disfarcesDisponiveis;
    }
    
    //getter
    public int getDisfarcesDisponiveis(){
        return disfarcesDisponiveis;
    }
    
    //métodos
    public void usarDisfarce(){
        if(disfarcesDisponiveis > 0){
            disfarcesDisponiveis--;
        }
    }
    
    @Override
    public double chanceDeSucesso(Missao m){
        double chance = super.chanceDeSucesso(m);
        if(m.getTipo().equals("infiltracao") && disfarcesDisponiveis > 0){
            chance += 0.25;
        }
        return Math.min(chance, 0.95);
    }
}
