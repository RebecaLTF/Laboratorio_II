package lista_03.questao06;

public class Figurinha {
    private int numero;
    private String jogador;
    private String selecao;
    
    //construtor
    public Figurinha(int numero, String jogador, String selecao){
        setNumero(numero);
        setJogador(jogador);
        setSelecao(selecao);
    }
    
    //setters
    public void setNumero(int numero){
        if(numero < 1 || numero > 30){
            throw new IllegalArgumentException("O número deve estar entre 1 e 30");
        }
        this.numero = numero;
    }
    
    public void setJogador(String jogador){
        this.jogador = jogador;
    }
    
    public void setSelecao(String selecao){
        this.selecao = selecao;
    }
    
    //getters
    public int getNumero(){
        return numero;
    }
    
    public String getJogador(){
        return jogador;
    }
    
    public String getSelecao(){
        return selecao;
    }
    
    //métodos sobrescritos de Object
    @Override
    public String toString(){
        return String.format("#%02d %s (%s)", numero, jogador, selecao);
    }
    
    @Override
    public boolean equals(Object o){
        if(o instanceof Figurinha){
            Figurinha outra = (Figurinha) o;
            return numero == outra.numero; //mesmo número = mesma figurinha
        }
        return false;
    }
}
