package lista_03.questao10;

public class CarroEletrico extends VeiculoCompartilhado {
    //construtor
    public CarroEletrico(int bateria){
        super(bateria);
    }
    
    //métodos sobrescritos
    @Override
    public double calcularTarifa(int minutos){
        return 1.20 * minutos + 8.00; //minutos + seguro
    }
    
    @Override
    public boolean podeAlugar(){
        return getDisponivel() && getBateria() >= 40;
    }
    
    //método próprio
    public void carregar(){
        setBateria(100);
    }
}
