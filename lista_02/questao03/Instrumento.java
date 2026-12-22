package lista_02.questao03;

public class Instrumento {
    private String nome;
    private boolean afinado;
    protected int volume;

    //construtor
    public Instrumento(String nome, boolean afinado, int volume){
        setNome(nome);
        setAfinado(afinado);
        setVolume(volume);
    }

    //setters
    public void setNome(String nome){
        this.nome = nome;
    }

    public void setAfinado(boolean afinado){
        this.afinado = afinado;
    }

    // aceita de 0 a 10; fora disso avisa e não altera nada
    public void setVolume(int volume){
        if(volume >= 0 && volume <= 10){
            this.volume = volume;
        } else{
            System.out.println("Volume inválido");
        }
    }

    //getters
    public String getNome(){
        return nome;
    }

    public boolean getAfinado(){
        return afinado;
    }

    public int getVolume(){
        return volume;
    }

    //métodos
    public void afinar(){
        afinado = true;
    }
}
