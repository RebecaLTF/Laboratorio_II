package lista_02.questao06;

public class Velociraptor extends Dinossauro {
    private int tamanhoBando;
    
    //construtor
    public Velociraptor(String nome, double peso, int fome, int tamanhoBando){
        super(nome, peso, fome);
        setTamanhoBando(tamanhoBando);
    }
    
    //setter
    public void setTamanhoBando(int tamanhoBando){
        if(tamanhoBando >= 1){
            this.tamanhoBando = tamanhoBando;
        } else{
            this.tamanhoBando = 1; //pelo menos ele mesmo
        }
    }
    
    //getter
    public int getTamanhoBando(){
        return tamanhoBando;
    }
    
    //métodos sobrescritos
    @Override
    public void comer(String alimento){
        if(alimento.equals("carne")){
            setFome(getFome() - 10 * tamanhoBando);
            System.out.println(getNome() + " caçou em bando de " + tamanhoBando);
        } else{
            System.out.println(getNome() + " recusou " + alimento);
        }
    }
    
    @Override
    public String rugir(){
        return getNome() + ": Skrrreee!";
    }
}
