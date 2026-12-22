package lista_03.questao02;

public class Mago {
    private String nome;
    private int mana = 100;
    
    //construtor
    public Mago(String nome){
        setNome(nome);
    }
    
    //setters
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public void setMana(int mana){
        if(mana < 0){
            this.mana = 0;
        } else{
            this.mana = mana;
        }
    }
    
    //getters
    public String getNome(){
        return nome;
    }
    
    public int getMana(){
        return mana;
    }
    
    //método auxiliar: gasta a mana se for suficiente
    public boolean gastarMana(int custo){
        if(mana >= custo){
            mana -= custo;
            return true;
        }
        System.out.println("Mana insuficiente");
        return false;
    }
    
    //métodos sobrecarregados
    public void lancarFeitico(){
        if(gastarMana(5)){
            System.out.println(nome + " lança uma faísca simples");
        }
    }
    
    public void lancarFeitico(String alvo){
        if(gastarMana(15)){
            System.out.println(nome + " lança um raio em " + alvo);
        }
    }
    
    public void lancarFeitico(String alvo, int intensidade){
        if(intensidade < 1 || intensidade > 3){
            System.out.println("Intensidade inválida (use de 1 a 3)");
            return;
        }
        if(gastarMana(15 * intensidade)){
            System.out.println(nome + " lança um raio em " + alvo + " com intensidade " + intensidade);
        }
    }
}
