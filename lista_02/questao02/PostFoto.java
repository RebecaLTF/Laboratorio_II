package lista_02.questao02;

public class PostFoto extends Post {
    private String filtro;
    
    //construtor
    public PostFoto(String autor, String texto, String filtro){
        super(autor, texto);
        this.filtro = filtro;
    }
    
    //setter
    public void setFiltro(String filtro){
        this.filtro = filtro;
    }
    
    //getter
    public String getFiltro(){
        return filtro;
    }
    
    //método sobrescrito
    @Override
    public int engajamento(){
        return super.engajamento() * 2; //cada curtida vale 2 pontos
    }
}
