package lista_03.questao05;

public class Pocao extends Item{
    private int cura;
    private boolean usada = false;
    
    //construtor
    public Pocao(String nome, double peso, int cura){
        super(nome, peso);
        setCura(cura);
    }
    
    //setter
    public void setCura(int cura){
        if(cura < 0){
            this.cura = 0;
        } else{
            this.cura = cura;
        }
    }
    
    //getter
    public int getCura(){
        return cura;
    }
    
    //métodos
    @Override
    public void usar(){
        if(usada){
            System.out.println(getNome() + " já está vazia");
        } else{
            usada = true;
            System.out.println(getNome() + " curou " + cura + " de vida");
        }
    }
    
    public boolean estaVazia(){
        return usada;
    }
}
