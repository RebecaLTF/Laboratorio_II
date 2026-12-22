package lista_02.questao09;

public class ArCondicionado extends Dispositivo {
    private int temperatura;
    
    //construtor
    public ArCondicionado(String nome, int temperatura){
        super(nome);
        setTemperatura(temperatura);
    }
    
    //setter
    public void setTemperatura(int temperatura){
        if(temperatura < 16){
            this.temperatura = 16;
        } else if(temperatura > 30){
            this.temperatura = 30;
        } else{
            this.temperatura = temperatura;
        }
    }
    
    //getter
    public int getTemperatura(){
        return temperatura;
    }
    
    //método sobrescrito
    @Override
    public String status(){
        return super.status() + " | temperatura: " + temperatura + " °C";
    }
}
