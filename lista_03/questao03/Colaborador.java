package lista_03.questao03;

public class Colaborador {
    private String nome;
    private double salarioBase;
    
    //construtor
    public Colaborador(String nome, double salarioBase){
        setNome(nome);
        setSalarioBase(salarioBase);
    }
    
    //setters
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public void setSalarioBase(double salarioBase){
        if(salarioBase < 1518.00){
            throw new IllegalArgumentException("O salário base não pode ser menor que 1518.00");
        }
        this.salarioBase = salarioBase;
    }
    
    //getters
    public String getNome(){
        return nome;
    }
    
    public double getSalarioBase(){
        return salarioBase;
    }
    
    //métodos
    public double calcularPagamento(){
        return salarioBase;
    }
    
    @Override
    public String toString(){
        return String.format("%s - Pagamento: R$ %.2f", nome, calcularPagamento());
    }
}
