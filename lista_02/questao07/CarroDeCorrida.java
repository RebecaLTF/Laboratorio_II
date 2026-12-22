package lista_02.questao07;

public class CarroDeCorrida extends Carro {
    private int numero;
    private boolean turbo;
    
    //construtor
    public CarroDeCorrida(String modelo, String cor, int numero, boolean turbo){
        super(modelo, cor);
        setNumero(numero);
        setTurbo(turbo);
        System.out.println("Construtor de CarroDeCorrida executando");
    }
    
    //setters
    public void setNumero(int numero){
        this.numero = numero;
    }
    
    public void setTurbo(boolean turbo){
        this.turbo = turbo;
    }
    
    //getters
    public int getNumero(){
        return numero;
    }
    
    public boolean getTurbo(){
        return turbo;
    }
    
    //método sobrescrito
    @Override
    public void acelerar(){
        super.acelerar();
        if(turbo){
            setVelocidade(getVelocidade() * 2); //o setter já limita em 350
        }
    }
}
