package lista_03.questao03;

public class Programador extends Colaborador {
    private int bugsCorrigidos;
    
    //construtor
    public Programador(String nome, double salarioBase, int bugsCorrigidos){
        super(nome, salarioBase);
        setBugsCorrigidos(bugsCorrigidos);
    }
    
    //setter
    public void setBugsCorrigidos(int bugsCorrigidos){
        if(bugsCorrigidos < 0){
            this.bugsCorrigidos = 0;
        } else{
            this.bugsCorrigidos = bugsCorrigidos;
        }
    }
    
    //getter
    public int getBugsCorrigidos(){
        return bugsCorrigidos;
    }
    
    //métodos sobrescritos
    @Override
    public double calcularPagamento(){
        return super.calcularPagamento() + 15.00 * bugsCorrigidos;
    }
    
    @Override
    public String toString(){
        return "Programador " + super.toString() + " (" + bugsCorrigidos + " bugs corrigidos)";
    }
}
