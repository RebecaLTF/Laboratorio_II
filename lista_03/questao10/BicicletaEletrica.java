package lista_03.questao10;

public class BicicletaEletrica extends VeiculoCompartilhado {
    //construtor
    public BicicletaEletrica(int bateria){
        super(bateria);
    }
    
    //métodos sobrescritos
    @Override
    public double calcularTarifa(int minutos){
        return 0.40 * minutos;
    }
    
    @Override
    public void consumirBateria(int minutos){
        setBateria(getBateria() - minutos / 2); //1% a cada 2 minutos
    }
}
