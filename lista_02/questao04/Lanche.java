package lista_02.questao04;

public class Lanche {
    private String nome;
    private double precoBase;

    //construtor
    public Lanche(String nome, double precoBase){
        setNome(nome);
        setPrecoBase(precoBase);
    }

    //setters
    public void setNome(String nome){
        this.nome = nome;
    }

    public void setPrecoBase(double precoBase){
        this.precoBase = precoBase;
    }

    //getters
    public String getNome(){
        return nome;
    }

    public double getPrecoBase(){
        return precoBase;
    }

    //métodos
    public double calcularPreco(){
        return precoBase;
    }

    public String descricao(){
        return String.format("%s - R$ %.2f", nome, calcularPreco());
    }
}
