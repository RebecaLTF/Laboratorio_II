package lista_02.questao01;

public class Robo {
    private String nome;
    private int bateria = 100;
    
    //construtor
    public Robo(String nome){
        this.nome = nome;
    }
    
    //setter
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public void setBateria(int bateria){
        if(bateria < 0){
            this.bateria = 0;
        } else if(bateria > 100){
            this.bateria = 100;
        } else{
            this.bateria = bateria;
        }
    }
    
    //getters
    public String getNome(){
        return nome;
    }
    
    public int getBateria(){
        return bateria;
    }
    
    //métodos
    public void carregar(){
        bateria = 100;
    }
    
    public String status(){
        return "Nome: " + nome + "\n" + "Bateria: " + bateria + "%";
    }
}
