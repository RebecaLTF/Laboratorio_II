package lista_02.questao05;

public class Serie extends Midia {
    private int temporadas, episodiosPorTemporada, minutosPorEpisodio;
    
    //construtor
    public Serie(String titulo, int ano, int classificacao, int temporadas, int episodiosPorTemporada, int minutosPorEpisodio){
        super(titulo, ano, classificacao);
        setTemporadas(temporadas);
        setEpisodiosPorTemporada(episodiosPorTemporada);
        setMinutosPorEpisodio(minutosPorEpisodio);
    }
    //setters
    public void setTemporadas(int temporadas){
        if(temporadas >= 1){
            this.temporadas = temporadas;
        }
    }
    
    public void setEpisodiosPorTemporada(int episodiosPorTemporada){
        if(episodiosPorTemporada >= 1){
            this.episodiosPorTemporada = episodiosPorTemporada;
        }
    }
    
    public void setMinutosPorEpisodio(int minutosPorEpisodio){
        if(minutosPorEpisodio >= 1){
            this.minutosPorEpisodio = minutosPorEpisodio;
        }
    }
    
    //getters
     public int getTemporadas(){
         return temporadas;
     }
     
     public int getEpisodiosPorTemporada(){
         return episodiosPorTemporada;
     }
     
     public int getMinutosPorEpisodio(){
         return minutosPorEpisodio;
     }
    
    //método sobrescrito
    @Override
    public int duracaoTotalMinutos(){
        return minutosPorEpisodio * episodiosPorTemporada * temporadas;
    }
    
    @Override
    public String toString(){
        return super.toString() + " - Série, " + temporadas + " temporadas, "
        + episodiosPorTemporada + " episódios por temporada";
    }
}
