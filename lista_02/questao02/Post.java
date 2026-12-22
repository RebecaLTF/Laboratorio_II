package lista_02.questao02;

public class Post {
    private String autor, texto;
    private int curtidas = 0;
    
    //construtor
    public Post(String autor, String texto){
        this.autor = autor;
        this.texto = texto;
    }
    
    //setters
    public void setAutor(String autor){
        this.autor = autor;
    }
    
    public void setTexto(String texto){
        this.texto = texto;
    }
    
    public void setCurtidas(int curtidas){
        this.curtidas = curtidas;
    }
    
    //getters
    public String getAutor(){
        return autor;
    }
    
    public String getTexto(){
        return texto;
    }
    
    public int getCurtidas(){
        return curtidas;
    }
    
    
    //métodos
    public void curtir(){
        curtidas++;
    }
    
    public int engajamento(){
        return curtidas;
    }
}
