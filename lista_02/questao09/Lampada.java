package lista_02.questao09;

public class Lampada extends Dispositivo {
    private int brilho;
    private String cor;
    
    //construtor
    public Lampada(String nome, int brilho, String cor){
        super(nome);
        setBrilho(brilho);
        setCor(cor);
    }
    
    //setters
    public void setBrilho(int brilho){
        if(brilho < 0){
            this.brilho = 0;
        } else if(brilho > 100){
            this.brilho = 100;
        } else{
            this.brilho = brilho;
        }
    }
    
    public void setCor(String cor){
        this.cor = cor;
    }
    
    //getters
    public int getBrilho(){
        return brilho;
    }
    
    public String getCor(){
        return cor;
    }
    
    //método sobrescrito
    @Override
    public String status(){
        return super.status() + " | brilho: " + brilho + "% | cor: " + cor;
    }
}
