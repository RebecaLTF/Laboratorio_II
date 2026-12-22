package lista_02.questao04;

public class LancheVegano extends Lanche {
    //construtor
    public LancheVegano(String nome, double precoBase){
        super(nome, precoBase);
    }
    
    @Override
    public String descricao(){
        return super.descricao() + " (100% vegetal)";
    }
}
