package lista_01.questao11;

public class Zumbi {
    int id;
    String tipo;
    int vida;
    int velocidade;
    static int zumbisCriados = 0;

    public Zumbi(String tipo){
        zumbisCriados++;
        id = zumbisCriados; // id automático a partir do contador static (começa em 1)

        // "literal".equals(tipo) é seguro mesmo se tipo for null
        if("corredor".equals(tipo)){
            this.tipo = "corredor";
            vida = 30;
            velocidade = 6;
        } else if("tanque".equals(tipo)){
            this.tipo = "tanque";
            vida = 200;
            velocidade = 1;
        } else{ // "comum" ou tipo desconhecido
            this.tipo = "comum";
            vida = 50;
            velocidade = 2;
        }
    }

    static int tamanhoDaHorda(){
        return zumbisCriados;
    }
}
