package lista_02.questao08;

public class Treino {
    private String nome;
    private int duracaoMinutos;
    private int intensidade;
    
    //construtor
    public Treino(String nome, int duracaoMinutos, int intensidade){
        setNome(nome);
        setDuracaoMinutos(duracaoMinutos);
        setIntensidade(intensidade);
    }
    
    //setters
    public void setNome(String nome){
        if(nome == null || nome.trim().isEmpty()){
            throw new IllegalArgumentException("O nome do treino não pode ser vazio");
        }
        this.nome = nome;
    }
    
    public void setDuracaoMinutos(int duracaoMinutos){
        if(duracaoMinutos < 5 || duracaoMinutos > 240){
            throw new IllegalArgumentException("A duração deve estar entre 5 e 240 minutos");
        }
        this.duracaoMinutos = duracaoMinutos;
    }
    
    public void setIntensidade(int intensidade){
        if(intensidade < 1 || intensidade > 5){
            throw new IllegalArgumentException("A intensidade deve estar entre 1 e 5");
        }
        this.intensidade = intensidade;
    }
    
    //getters
    public String getNome(){
        return nome;
    }
    
    public int getDuracaoMinutos(){
        return duracaoMinutos;
    }
    
    public int getIntensidade(){
        return intensidade;
    }
    
    //método
    public double calcularCalorias(){
        return duracaoMinutos * intensidade * 2;
    }
}
