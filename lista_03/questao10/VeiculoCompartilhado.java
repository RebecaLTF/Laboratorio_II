package lista_03.questao10;

public class VeiculoCompartilhado {
    private static int contador = 0;
    private String codigo;
    private int bateria;
    private boolean disponivel;
    
    //construtor
    public VeiculoCompartilhado(int bateria){
        contador++;
        codigo = String.format("V%03d", contador); //V001, V002...
        setBateria(bateria);
        setDisponivel(true);
    }
    
    //setters
    public void setBateria(int bateria){
        if(bateria < 0){
            this.bateria = 0;
        } else if(bateria > 100){
            this.bateria = 100;
        } else{
            this.bateria = bateria;
        }
    }
    
    public void setDisponivel(boolean disponivel){
        this.disponivel = disponivel;
    }
    
    //getters
    public String getCodigo(){
        return codigo;
    }
    
    public int getBateria(){
        return bateria;
    }
    
    public boolean getDisponivel(){
        return disponivel;
    }
    
    //métodos
    public double calcularTarifa(int minutos){
        return 1.00 * minutos;
    }
    
    //sobrecarga: chama a versão sem cupom (a da subclasse real) e aplica o desconto
    public double calcularTarifa(int minutos, String cupom){
        double tarifa = calcularTarifa(minutos);
        if(cupom.equals("PRIMEIRA")){
            return tarifa * 0.5;
        } else if(cupom.equals("NOITE")){
            return tarifa * 0.8;
        } else{
            throw new IllegalArgumentException("Cupom inexistente: " + cupom);
        }
    }
    
    public boolean podeAlugar(){
        return disponivel && bateria >= 20;
    }
    
    public void consumirBateria(int minutos){
        setBateria(bateria - minutos); //padrão: 1% por minuto
    }
    
    @Override
    public String toString(){
        return codigo + " - " + getClass().getSimpleName() + " | bateria: " + bateria
            + "% | " + (disponivel ? "disponível" : "indisponível");
    }
}
