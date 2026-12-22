package lista_03.questao09;

public class Ogro extends Inimigo {
    private int armadura;
    
    //construtor
    public Ogro(String nome, int armadura){
        super(nome, 200, 40);
        setArmadura(armadura);
    }
    
    //setter
    public void setArmadura(int armadura){
        if(armadura < 0){
            this.armadura = 0;
        } else{
            this.armadura = armadura;
        }
    }
    
    //getter
    public int getArmadura(){
        return armadura;
    }
    
    //método sobrescrito
    @Override
    public void receberDano(int dano){
        super.receberDano(dano / 2); //sofre só metade do dano
    }
}
