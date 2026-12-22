package lista_03.questao08;

public class Ingresso3D extends Ingresso {
    //construtor
    public Ingresso3D(String filme, String assento){
        super(filme, assento);
    }
    
    //método sobrescrito
    @Override
    public double calcularPreco(){
        return super.calcularPreco() + 12.00; //óculos
    }
}
