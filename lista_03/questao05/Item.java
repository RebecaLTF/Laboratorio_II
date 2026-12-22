package lista_03.questao05;

public class Item {
    private String nome;
    private double peso;
    
    //construtor
    public Item(String nome, double peso){
        setNome(nome);
        setPeso(peso);
    }
    
    //setters
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public void setPeso(double peso){
        if(peso < 0){
            this.peso = 0;
        } else{
            this.peso = peso;
        }
    }
    
    //getters
    public String getNome(){
        return nome;
    }
    
    public double getPeso(){
        return peso;
    }
    
    //método
    public void usar(){
        System.out.println("Você usou o item " + nome);
    }
}
