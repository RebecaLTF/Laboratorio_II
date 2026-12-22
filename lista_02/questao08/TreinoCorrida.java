package lista_02.questao08;

public class TreinoCorrida extends Treino {
    private double distanciaKm;
    
    //construtor
    public TreinoCorrida(String nome, int duracaoMinutos, int intensidade, double distanciaKm){
        super(nome, duracaoMinutos, intensidade);
        setDistanciaKm(distanciaKm);
    }
    
    //setter
    public void setDistanciaKm(double distanciaKm){
        if(distanciaKm <= 0){
            throw new IllegalArgumentException("A distância deve ser maior que 0");
        }
        this.distanciaKm = distanciaKm;
    }
    
    //getter
    public double getDistanciaKm(){
        return distanciaKm;
    }
    
    //métodos
    @Override
    public double calcularCalorias(){
        return super.calcularCalorias() + 60 * distanciaKm;
    }
    
    public double pace(){
        return getDuracaoMinutos() / distanciaKm; //minutos por km
    }
}
