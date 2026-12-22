package lista_02.questao10;

public class Piloto extends Agente {
    private String veiculo;
    
    //construtor
    public Piloto(String codinome, int nivelAcesso, String veiculo){
        super(codinome, nivelAcesso);
        setVeiculo(veiculo);
    }
    
    //setter
    public void setVeiculo(String veiculo){
        this.veiculo = veiculo;
    }
    
    //getter
    public String getVeiculo(){
        return veiculo;
    }
    
    //método sobrescrito
    @Override
    public double chanceDeSucesso(Missao m){
        double chance = super.chanceDeSucesso(m);
        if(m.getTipo().equals("fuga")){
            chance += 0.25;
        }
        return Math.min(chance, 0.95);
    }
}
