package lista_02.questao05;

public class Filme extends Midia {
    private int duracaoMinutos;
    
    //construtor
    public Filme(String titulo, int ano, int classificacao, int duracaoMinutos){
        super(titulo, ano, classificacao);
        setDuracao(duracaoMinutos);
    }
    
    //setter
    public void setDuracao(int duracaoMinutos){
        this.duracaoMinutos = duracaoMinutos;
    }
    
    //getter
    public int getDuracao(){
        return duracaoMinutos;
    }
    
    //métodos sobrescritos
    @Override
    public int duracaoTotalMinutos(){
        return duracaoMinutos;
    }
    
    @Override
    public String toString(){
        return super.toString() + " - Filme, " + duracaoMinutos + " min";
    }
}
