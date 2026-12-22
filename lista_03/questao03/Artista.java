package lista_03.questao03;

public class Artista extends Colaborador {
    private int assetsEntregues;
    
    //construtor
    public Artista(String nome, double salarioBase, int assetsEntregues){
        super(nome, salarioBase);
        setAssetsEntregues(assetsEntregues);
    }
    
    //setter
    public void setAssetsEntregues(int assetsEntregues){
        if(assetsEntregues < 0){
            this.assetsEntregues = 0;
        } else{
            this.assetsEntregues = assetsEntregues;
        }
    }
    
    //getter
    public int getAssetsEntregues(){
        return assetsEntregues;
    }
    
    //métodos sobrescritos
    @Override
    public double calcularPagamento(){
        return super.calcularPagamento() + 80.00 * assetsEntregues;
    }
    
    @Override
    public String toString(){
        return "Artista " + super.toString() + " (" + assetsEntregues + " assets entregues)";
    }
}
