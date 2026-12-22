package lista_03.questao10;

public class Usuario {
    private String nome;
    private double saldo;
    private boolean temCNH;
    
    //construtor
    public Usuario(String nome, boolean temCNH){
        setNome(nome);
        setTemCNH(temCNH);
        saldo = 0;
    }
    
    //setters (o saldo não tem setter: só muda por recarregar e pagar)
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public void setTemCNH(boolean temCNH){
        this.temCNH = temCNH;
    }
    
    //getters
    public String getNome(){
        return nome;
    }
    
    public double getSaldo(){
        return saldo;
    }
    
    public boolean getTemCNH(){
        return temCNH;
    }
    
    //métodos
    public void recarregar(double valor){
        if(valor <= 0){
            throw new IllegalArgumentException("O valor da recarga deve ser positivo");
        }
        saldo += valor;
    }
    
    public boolean pagar(double valor){
        if(valor > saldo){
            return false; //sem saldo
        }
        saldo -= valor;
        return true;
    }
}
