package lista_03.questao08;

public class IngressoIMAX extends Ingresso3D {
    //construtor
    public IngressoIMAX(String filme, String assento){
        super(filme, assento);
    }
    
    //método sobrescrito
    @Override
    public double calcularPreco(){
        return super.calcularPreco() + 10.00;
    }
}
