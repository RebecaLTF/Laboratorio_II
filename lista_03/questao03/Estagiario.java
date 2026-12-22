package lista_03.questao03;

public class Estagiario extends Colaborador {
    private int horasSemanais;
    
    //construtor
    public Estagiario(String nome, double salarioBase, int horasSemanais){
        super(nome, salarioBase);
        setHorasSemanais(horasSemanais);
    }
    
    //setter
    public void setHorasSemanais(int horasSemanais){
        if(horasSemanais < 20 || horasSemanais > 30){
            throw new IllegalArgumentException("As horas semanais devem estar entre 20 e 30");
        }
        this.horasSemanais = horasSemanais;
    }
    
    //getter
    public int getHorasSemanais(){
        return horasSemanais;
    }
    
    //métodos sobrescritos
    @Override
    public double calcularPagamento(){
        return super.calcularPagamento() * horasSemanais / 30.0;
    }
    
    @Override
    public String toString(){
        return "Estagiário " + super.toString() + " (" + horasSemanais + " h semanais)";
    }
}
