package lista_02.questao03;

public class Bateria extends Instrumento {
    private int quantidadePratos;
    
    //construtor
    public Bateria(String nome, boolean afinado, int volume, int quantidadePratos){
        super(nome, afinado, volume);
        setQuantidadePratos(quantidadePratos);
    }
    
    //setter
    public void setQuantidadePratos(int quantidadePratos){
        this.quantidadePratos = quantidadePratos;
    }
    
    //getter
    public int getQuantidadePratos(){
        return quantidadePratos;
    }
    
    //método
    public void viradaDeBateria(){
        if(volume + 2 <= 10){
            volume += 2;
        }else{
            volume = 10;
        }
    }
}
