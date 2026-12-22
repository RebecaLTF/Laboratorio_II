package lista_02.questao02;

public class PostVideo extends Post {
    private int duracaoSegundos;
    
    //construtores
    public PostVideo(String autor, String texto, int duracaoSegundos){
        super(autor, texto);
        this.duracaoSegundos = duracaoSegundos;
    }
    
    public PostVideo(String autor, String texto){
        this(autor, texto, 15); //duração padrão de 15 segundos
    }
    
    //setter
    public void setDuracao(int duracaoSegundos){
        this.duracaoSegundos = duracaoSegundos;
    }
    
    //getter
    public int getDuracao(){
        return duracaoSegundos;
    }
    
    //método sobrescrito
    @Override
    public int engajamento(){
        return super.engajamento() + duracaoSegundos / 10; //1 ponto a cada 10 segundos
    }
}
