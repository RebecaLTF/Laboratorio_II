package lista_02.questao08;

public class TreinoMusculacao extends Treino {
    private int series;
    private int repeticoes;
    
    //construtor
    public TreinoMusculacao(String nome, int duracaoMinutos, int intensidade, int series, int repeticoes){
        super(nome, duracaoMinutos, intensidade);
        setSeries(series);
        setRepeticoes(repeticoes);
    }
    
    //setters
    public void setSeries(int series){
        if(series < 1 || series > 10){
            throw new IllegalArgumentException("As séries devem estar entre 1 e 10");
        }
        this.series = series;
    }
    
    public void setRepeticoes(int repeticoes){
        if(repeticoes < 1 || repeticoes > 30){
            throw new IllegalArgumentException("As repetições devem estar entre 1 e 30");
        }
        this.repeticoes = repeticoes;
    }
    
    //getters
    public int getSeries(){
        return series;
    }
    
    public int getRepeticoes(){
        return repeticoes;
    }
    
    //método sobrescrito
    @Override
    public double calcularCalorias(){
        return super.calcularCalorias() + 0.5 * series * repeticoes;
    }
}
