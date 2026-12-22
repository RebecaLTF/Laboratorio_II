package lista_02.questao03;

public class Guitarra extends Instrumento {
    private int numeroCordas;

    //construtor
    public Guitarra(String nome, boolean afinado, int volume, int numeroCordas){
        super(nome, afinado, volume);
        setNumeroCordas(numeroCordas);
    }

    //setter: só 6 ou 7 cordas, qualquer outro valor vira 6
    public void setNumeroCordas(int numeroCordas){
        if(numeroCordas == 6 || numeroCordas == 7){
            this.numeroCordas = numeroCordas;
        } else{
            this.numeroCordas = 6;
        }
    }

    //getter
    public int getNumeroCordas(){
        return numeroCordas;
    }

    //método
    public void solo(){
        // TESTE 1: acessar nome diretamente dentro de Guitarra
        // System.out.println(nome);
        // erro de compilação: nome has private access in Instrumento
        // (para ler o nome, é preciso usar getNome())

        // TESTE 2: acessar volume diretamente: funciona, porque volume é protected
        if(getAfinado() && volume > 5){
            System.out.println("Solo de guitarra!!");
        } else{
            System.out.println("Não foi possível fazer o solo!");
        }
    }
}
