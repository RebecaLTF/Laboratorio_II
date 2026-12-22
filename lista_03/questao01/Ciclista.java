package lista_03.questao01;

public class Ciclista extends Entregador {
    //construtor
    public Ciclista(String nome, int pedidosEntregues){
        super(nome, pedidosEntregues);
    }
    
    //métodos sobrescritos
    @Override
    public String meio(){
        return "bicicleta";
    }
    
    @Override
    public double tempoEstimado(double distanciaKm){
        return 4 * distanciaKm;
    }
}
