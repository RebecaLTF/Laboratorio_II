package lista_02.questao10;

public class Missao {
    private String nome;
    private String tipo;
    private int dificuldade;
    
    //construtor
    public Missao(String nome, String tipo, int dificuldade){
        setNome(nome);
        setTipo(tipo);
        setDificuldade(dificuldade);
    }
    
    //setters
    public void setNome(String nome){
        if(nome == null || nome.trim().isEmpty()){
            throw new IllegalArgumentException("O nome da missão não pode ser vazio");
        }
        this.nome = nome;
    }
    
    public void setTipo(String tipo){
        if(tipo == null || !(tipo.equals("invasao") || tipo.equals("infiltracao") || tipo.equals("fuga"))){
            throw new IllegalArgumentException("Tipo deve ser invasao, infiltracao ou fuga");
        }
        this.tipo = tipo;
    }
    
    public void setDificuldade(int dificuldade){
        if(dificuldade < 1 || dificuldade > 5){
            throw new IllegalArgumentException("A dificuldade deve estar entre 1 e 5");
        }
        this.dificuldade = dificuldade;
    }
    
    //getters
    public String getNome(){
        return nome;
    }
    
    public String getTipo(){
        return tipo;
    }
    
    public int getDificuldade(){
        return dificuldade;
    }
}
