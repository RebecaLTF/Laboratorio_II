package lista_03.questao01;

public class Entregador {
    private String nome;
    private int pedidosEntregues;
    
    //construtor
    public Entregador(String nome, int pedidosEntregues){
        setNome(nome);
        setPedidosEntregues(pedidosEntregues);
    }
    
    //setters
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public void setPedidosEntregues(int pedidosEntregues){
        if(pedidosEntregues < 0){
            this.pedidosEntregues = 0;
        } else{
            this.pedidosEntregues = pedidosEntregues;
        }
    }
    
    //getters
    public String getNome(){
        return nome;
    }
    
    public int getPedidosEntregues(){
        return pedidosEntregues;
    }
    
    //métodos
    public String meio(){
        return "a pé";
    }
    
    public double tempoEstimado(double distanciaKm){
        return 12 * distanciaKm;
    }
}
