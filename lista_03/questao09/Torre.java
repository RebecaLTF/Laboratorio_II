package lista_03.questao09;

public class Torre {
    private String nome;
    private int custo;
    
    //construtor
    public Torre(String nome, int custo){
        setNome(nome);
        setCusto(custo);
    }
    
    //setters
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public void setCusto(int custo){
        if(custo < 0){
            this.custo = 0;
        } else{
            this.custo = custo;
        }
    }
    
    //getters
    public String getNome(){
        return nome;
    }
    
    public int getCusto(){
        return custo;
    }
    
    //métodos
    public boolean acerta(Inimigo alvo){
        return true; //por padrão acerta qualquer inimigo
    }
    
    public void atacar(Inimigo alvo){
        //torre genérica: dano simples de 1
        alvo.receberDano(1);
    }
}
