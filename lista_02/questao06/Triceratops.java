package lista_02.questao06;

public class Triceratops extends Dinossauro {
    //construtor
    public Triceratops(String nome, double peso, int fome){
        super(nome, peso, fome);
    }
    
    //métodos sobrescritos
    @Override
    public void comer(String alimento){
        if(alimento.equals("plantas")){
            setFome(getFome() - 30);
            System.out.println(getNome() + " mastigou plantas");
        } else{
            System.out.println(getNome() + " recusou " + alimento);
        }
    }
    
    @Override
    public String rugir(){
        return getNome() + ": Muuuooorrr!";
    }
}
