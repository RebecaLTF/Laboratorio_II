package lista_03.questao10;

public class Patinete extends VeiculoCompartilhado {
    //construtor
    public Patinete(int bateria){
        super(bateria);
    }
    
    //métodos sobrescritos
    @Override
    public double calcularTarifa(int minutos){
        return 1.00 + 0.50 * minutos; //desbloqueio + minutos
    }
    
    @Override
    public void consumirBateria(int minutos){
        setBateria(getBateria() - minutos); //1% por minuto
    }
}
