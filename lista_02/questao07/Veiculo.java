package lista_02.questao07;

public class Veiculo {
    private String modelo;
    private int velocidade;
    private static int veiculosNaPista = 0;
    
    //construtor
    public Veiculo(String modelo){
        setModelo(modelo);
        setVelocidade(0);
        veiculosNaPista++;
        System.out.println("Construtor de Veiculo executando");
    }
    
    //setters
    public void setModelo(String modelo){
        this.modelo = modelo;
    }
    
    public void setVelocidade(int velocidade){
        if(velocidade < 0){
            this.velocidade = 0;
        } else if(velocidade > 350){
            this.velocidade = 350;
        } else{
            this.velocidade = velocidade;
        }
    }
    
    //getters
    public String getModelo(){
        return modelo;
    }
    
    public int getVelocidade(){
        return velocidade;
    }
    
    public static int getVeiculosNaPista(){
        return veiculosNaPista;
    }
    
    //método
    public void acelerar(){
        setVelocidade(getVelocidade() + 10);
    }
}
