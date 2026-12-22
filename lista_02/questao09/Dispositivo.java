package lista_02.questao09;

public class Dispositivo {
    private String nome;
    private boolean ligado;
    
    //construtor
    public Dispositivo(String nome){
        setNome(nome);
        setLigado(false);
    }
    
    //setters
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public void setLigado(boolean ligado){
        this.ligado = ligado;
    }
    
    //getters
    public String getNome(){
        return nome;
    }
    
    public boolean getLigado(){
        return ligado;
    }
    
    //métodos
    public void ligar(){
        ligado = true;
    }
    
    public void desligar(){
        ligado = false;
    }
    
    public String status(){
        return nome + " - " + (ligado ? "ligado" : "desligado");
    }
}
