package lista_03.questao06;

public class FigurinhaBrilhante extends Figurinha {
    //construtor
    public FigurinhaBrilhante(int numero, String jogador, String selecao){
        super(numero, jogador, selecao);
    }
    
    //método sobrescrito
    @Override
    public String toString(){
        return super.toString() + " ★ BRILHANTE";
    }
}
