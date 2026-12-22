package lista_02.questao09;

public class CaixaDeSom extends Dispositivo {
    private int volume;
    private String musicaAtual;
    
    //construtor
    public CaixaDeSom(String nome, int volume, String musicaAtual){
        super(nome);
        setVolume(volume);
        setMusicaAtual(musicaAtual);
    }
    
    //setters
    public void setVolume(int volume){
        if(volume < 0){
            this.volume = 0;
        } else if(volume > 10){
            this.volume = 10;
        } else{
            this.volume = volume;
        }
    }
    
    public void setMusicaAtual(String musicaAtual){
        this.musicaAtual = musicaAtual;
    }
    
    //getters
    public int getVolume(){
        return volume;
    }
    
    public String getMusicaAtual(){
        return musicaAtual;
    }
    
    //método sobrescrito
    @Override
    public String status(){
        return super.status() + " | volume: " + volume + " | música: " + musicaAtual;
    }
}
