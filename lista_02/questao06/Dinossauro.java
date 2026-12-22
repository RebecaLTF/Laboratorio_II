package lista_02.questao06;

public class Dinossauro {
    private String nome;
    private double peso;
    private int fome;
    
    //construtor
    public Dinossauro(String nome, double peso, int fome){
        setNome(nome);
        setPeso(peso);
        setFome(fome);
    }
    
    //setters
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public void setPeso(double peso){
        this.peso = peso;
    }
    
    public void setFome(int fome){
        //a fome fica sempre entre 0 e 100
        if(fome < 0){
            this.fome = 0;
        } else if(fome > 100){
            this.fome = 100;
        } else{
            this.fome = fome;
        }
    }
    
    //getters
    public String getNome(){
        return nome;
    }
    
    public double getPeso(){
        return peso;
    }
    
    public int getFome(){
        return fome;
    }
    
    //métodos
    public void comer(String alimento){
        System.out.println(nome + " comeu " + alimento);
    }
    
    public String rugir(){
        return nome + " ruge!";
    }
}
