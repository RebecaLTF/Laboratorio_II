package lista_02.questao10;

public class Hacker extends Agente {
    private String linguagemFavorita;
    
    //construtor
    public Hacker(String codinome, int nivelAcesso, String linguagemFavorita){
        super(codinome, nivelAcesso);
        setLinguagemFavorita(linguagemFavorita);
    }
    
    //setter
    public void setLinguagemFavorita(String linguagemFavorita){
        this.linguagemFavorita = linguagemFavorita;
    }
    
    //getter
    public String getLinguagemFavorita(){
        return linguagemFavorita;
    }
    
    //método sobrescrito
    @Override
    public double chanceDeSucesso(Missao m){
        double chance = super.chanceDeSucesso(m);
        if(m.getTipo().equals("invasao")){
            chance += 0.25;
        }
        return Math.min(chance, 0.95);
    }
}
