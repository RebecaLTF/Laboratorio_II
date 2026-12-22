package lista_03.questao07;

public class Criatura {
    private String nome;
    private int vida;
    private int ataque;
    
    //construtor
    public Criatura(String nome, int vida, int ataque){
        setNome(nome);
        setVida(vida);
        setAtaque(ataque);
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
    
    public void setAtaque(int ataque){
        if(ataque < 0){
            this.ataque = 0;
        } else{
            this.ataque = ataque;
        }
    }
    
    //getters
    public String getNome(){
        return nome;
    }
    
    public int getVida(){
        return vida;
    }
    
    public int getAtaque(){
        return ataque;
    }
    
    //métodos
    public String grito(){
        return nome + " ruge!";
    }
    
    public int multiplicador(Criatura alvo){
        return 100;
    }
    
    //só existe aqui: usa grito() e multiplicador() da subclasse real
    public void atacar(Criatura alvo){
        System.out.println(grito());
        int dano = ataque * multiplicador(alvo) / 100;
        alvo.setVida(alvo.getVida() - dano);
        System.out.println(nome + " atacou " + alvo.getNome() + " e causou " + dano
            + " de dano. Vida de " + alvo.getNome() + ": " + alvo.getVida());
    }
}
