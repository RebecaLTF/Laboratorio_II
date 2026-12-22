package lista_03.questao01;

public class Motoboy extends Entregador {
    //construtor
    public Motoboy(String nome, int pedidosEntregues){
        super(nome, pedidosEntregues);
    }
    
    //métodos sobrescritos
    @Override
    public String meio(){
        return "moto";
    }
    
    @Override
    public double tempoEstimado(double distanciaKm){
        return 2 * distanciaKm + 5; //5 minutos fixos para estacionar
    }
}
