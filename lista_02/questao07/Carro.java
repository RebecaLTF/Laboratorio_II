package lista_02.questao07;

public class Carro extends Veiculo {
    private String cor;
    
    //construtor
    public Carro(String modelo, String cor){
        super(modelo);
        setCor(cor);
        System.out.println("Construtor de Carro executando");
    }
    
    //setter
    public void setCor(String cor){
        this.cor = cor;
    }
    
    //getter
    public String getCor(){
        return cor;
    }
    
    //método sobrescrito
    @Override
    public void acelerar(){
        setVelocidade(getVelocidade() + 20);
    }
}
