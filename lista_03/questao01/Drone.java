package lista_03.questao01;

public class Drone extends Entregador {
    //construtor
    public Drone(String nome, int pedidosEntregues){
        super(nome, pedidosEntregues);
    }
    
    //métodos sobrescritos
    @Override
    public String meio(){
        return "drone";
    }
    
    @Override
    public double tempoEstimado(double distanciaKm){
        if(distanciaKm > 8){
            return -1; //fora do alcance
        }
        return 1 * distanciaKm;
    }
}
