package lista_02.questao04;

public class LancheMonstro extends Lanche {
    private int quantidadeCarnes;
    
    //construtor
    public LancheMonstro(String nome, double precoBase, int quantidadeCarnes){
        super(nome, precoBase);
        setCarnes(quantidadeCarnes); 
    }
    
    //setter
    public void setCarnes(int quantidadeCarnes){
        if(quantidadeCarnes >= 2 && quantidadeCarnes<= 5){
            this.quantidadeCarnes = quantidadeCarnes;
        } else{
            this.quantidadeCarnes = 2; //coloquei esse valor por ser o minimo
        }
    }
    
    //getter
    public int getCarnes(){
        return quantidadeCarnes;
    }
    
    //método sobrescrito
    @Override
    public double calcularPreco(){
        return super.calcularPreco() + 12.0*(quantidadeCarnes-1); 
    }
}
