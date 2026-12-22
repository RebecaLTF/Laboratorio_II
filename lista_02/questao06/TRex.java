package lista_02.questao06;

public class TRex extends Dinossauro {
    //construtor
    public TRex(String nome, double peso, int fome){
        super(nome, peso, fome);
    }
    
    //métodos sobrescritos
    @Override
    public void comer(String alimento){
        if(alimento.equals("carne")){
            setFome(getFome() - 50);
            System.out.println(getNome() + " devorou carne!");
        } else{
            System.out.println(getNome() + " recusou " + alimento);
        }
    }
    
    @Override
    public String rugir(){
        return getNome() + ": ROOOAAARRR!!!";
    }
}
