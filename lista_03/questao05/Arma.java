package lista_03.questao05;

public class Arma extends Item {
    private int dano;
    private int durabilidade = 100;
    
    //construtor
    public Arma(String nome, double peso, int dano){
        super(nome, peso);
        setDano(dano);
    }
    
    //setters
    public void setDano(int dano){
        if(dano < 0){
            this.dano = 0;
        } else{
            this.dano = dano;
        }
    }
    
    public void setDurabilidade(int durabilidade){
        if(durabilidade < 0){
            this.durabilidade = 0;
        } else if(durabilidade > 100){
            this.durabilidade = 100;
        } else{
            this.durabilidade = durabilidade;
        }
    }
    
    //getters
    public int getDano(){
        return dano;
    }
    
    public int getDurabilidade(){
        return durabilidade;
    }
    
    //métodos
    @Override
    public void usar(){
        if(durabilidade >= 10){
            setDurabilidade(durabilidade - 10);
            System.out.println(getNome() + " causou " + dano + " de dano. Durabilidade: " + durabilidade);
        } else{
            System.out.println(getNome() + " está quebrada, precisa ser afiada");
        }
    }
    
    public void afiar(){
        durabilidade = 100;
        System.out.println(getNome() + " foi afiada. Durabilidade: " + durabilidade);
    }
}
