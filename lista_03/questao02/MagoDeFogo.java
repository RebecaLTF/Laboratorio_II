package lista_03.questao02;

public class MagoDeFogo extends Mago {
    //construtor
    public MagoDeFogo(String nome){
        super(nome);
    }
    
    //método sobrescrito
    @Override
    public void lancarFeitico(String alvo){
        if(gastarMana(20)){
            System.out.println(getNome() + " lança uma bola de fogo em " + alvo);
        }
    }
}
