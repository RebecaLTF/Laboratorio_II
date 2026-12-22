package lista_03.questao09;

public class Inimigo {
    private String nome;
    private int vida;
    private int recompensa;
    
    //construtor
    public Inimigo(String nome, int vida, int recompensa){
        setNome(nome);
        setVida(vida);
        setRecompensa(recompensa);
    }
    
    //setters
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public void setVida(int vida){
        if(vida < 0){
            this.vida = 0;
        } else{
            this.vida = vida;
        }
    }
    
    public void setRecompensa(int recompensa){
        if(recompensa < 0){
            this.recompensa = 0;
        } else{
            this.recompensa = recompensa;
        }
    }
    
    //getters
    public String getNome(){
        return nome;
    }
    
    public int getVida(){
        return vida;
    }
    
    public int getRecompensa(){
        return recompensa;
    }
    
    //métodos
    public void receberDano(int dano){
        setVida(vida - dano);
    }
    
    public boolean estaVivo(){
        return vida > 0;
    }
    
    public boolean voa(){
        return false;
    }
}
