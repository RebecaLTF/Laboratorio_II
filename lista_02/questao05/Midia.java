package lista_02.questao05;

public class Midia {
    private String titulo;
    private int ano, classificacao;

    //construtor
    public Midia(String titulo, int ano, int classificacao){
        setTitulo(titulo);
        setAno(ano);
        setClassificacao(classificacao);
    }

    //setters
    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public void setAno(int ano){
        this.ano = ano;
    }

    // só aceita 0, 10, 12, 14, 16 ou 18; outro valor é rejeitado com exceção
    public void setClassificacao(int classificacao){
        switch(classificacao){
            case 0, 10, 12, 14, 16, 18:
                this.classificacao = classificacao;
                break;
            default:
                throw new IllegalArgumentException(
                    "Classificação inválida: " + classificacao + " (use 0, 10, 12, 14, 16 ou 18)");
        }
    }

    //getters
    public String getTitulo(){
        return titulo;
    }

    public int getAno(){
        return ano;
    }

    public int getClassificacao(){
        return classificacao;
    }

    //método
    public int duracaoTotalMinutos(){
        return 0;
    }

    @Override
    public String toString(){
        return titulo + " (" + ano + ") - Classificação: " + classificacao;
    }
}
