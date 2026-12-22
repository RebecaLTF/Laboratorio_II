package lista_02.questao04;

public class Combo extends Lanche {
    private char tamanhoBebida;
    
    //construtor
    public Combo(String nome, double precoBase, char tamanhoBebida){
        super(nome, precoBase);
        setTamanho(tamanhoBebida); 
    }
    
    //setter
    public void setTamanho(char tamanhoBebida){
        if(tamanhoBebida == 'P' || tamanhoBebida == 'M' || tamanhoBebida == 'G'){
            this.tamanhoBebida = tamanhoBebida;
        } else{
            this.tamanhoBebida = 'P'; //coloquei por ser o valor minimo
        }
    }
    
    //getter
    public char getTamanho(){
        return tamanhoBebida;
    }
    
    //método sobrescrito
    @Override
    public double calcularPreco(){
        double bebida = 0.0;
        switch(tamanhoBebida){
            case 'P':
                bebida = 5.0;
                break;
            case 'M':
                bebida = 7.0;
                break;
            case 'G':
                bebida = 9.0;
                break;
        }
        
        double total = super.calcularPreco() + 9.0 + bebida;
        
        return total - (0.1 * total);
    }
}
