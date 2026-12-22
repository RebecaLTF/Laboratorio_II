package lista_03.questao05;

public class Mapa extends Item {
    private String destino;
    
    //construtor
    public Mapa(String nome, double peso, String destino){
        super(nome, peso);
        setDestino(destino);
    }
    
    //setter
    public void setDestino(String destino){
        this.destino = destino;
    }
    
    //getter
    public String getDestino(){
        return destino;
    }
    
    //métodos
    @Override
    public void usar(){
        System.out.println(getNome() + " mostra o destino: " + destino);
    }
    
    public void marcarTesouro(int x, int y){
        System.out.println("Tesouro marcado em (" + x + ", " + y + ") no mapa " + getNome());
    }
}