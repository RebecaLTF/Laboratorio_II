package lista_01.questao15;

import java.util.Random;

public class Lutador {
    private int id, vidaMaxima, vida, ataque, defesa;
    private String nome;
    private int pocoes = 2;
    private static int qtdLutadores = 0;
    private static Random random = new Random();

    // dados do último golpe, usados pela Arena para montar o log
    private int ultimoDano;
    private boolean ultimoCritico;

    //construtores (sobrecarga)
    public Lutador(String nome, int vidaMaxima, int ataque, int defesa){
        setNome(nome);
        setVidaMaxima(vidaMaxima);
        setAtaque(ataque);
        setDefesa(defesa);
        qtdLutadores++; //só conta se todas as validações passaram
        this.id = qtdLutadores;
    }

    public Lutador(String nome){
        this(nome, 100, 10, 10);
    }

    //setters privados (menos pra id, vida e pocoes)
    private void setNome(String nome){
        if(nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Nome Inválido!");
        }else{
            this.nome = nome;
        }
    }

    private void setVidaMaxima(int vidaMaxima){
        if(vidaMaxima >= 50 && vidaMaxima <= 150){
            this.vidaMaxima = vidaMaxima;
            this.vida = vidaMaxima;
        } else{
            throw new IllegalArgumentException("Vida deve estar entre 50 e 150!");
        }
    }

    private void setAtaque(int ataque){
        if(ataque >= 1 && ataque <= 20){
            this.ataque = ataque;
        }else{
            throw new IllegalArgumentException("Ataque deve estar entre 1 e 20");
        }
    }

    private void setDefesa(int defesa){
        if(defesa >= 1 && defesa <= 20){
            this.defesa = defesa;
        }else{
            throw new IllegalArgumentException("Defesa deve estar entre 1 e 20");
        }
    }

    //getters de tudo
    public String getNome(){ return nome; }
    public int getVida(){ return vida; }
    public int getVidaMaxima(){ return vidaMaxima; }
    public int getId(){ return id; }
    public int getAtaque(){ return ataque; }
    public int getDefesa(){ return defesa; }
    public int getPocoes(){ return pocoes; }
    public int getUltimoDano(){ return ultimoDano; }
    public boolean isUltimoCritico(){ return ultimoCritico; }

    //métodos
    public void atacar(Lutador alvo){
        int dano = this.ataque - alvo.defesa;
        if(dano < 1){
            dano = 1;
        }

        ultimoCritico = random.nextInt(100) < 15; //15% de chance de crítico
        if(ultimoCritico){
            dano *= 2;
        }

        ultimoDano = dano;
        alvo.vida -= dano;
        if(alvo.vida < 0){
            alvo.vida = 0; //vida nunca fica negativa
        }
    }

    public boolean tomarPocao(){
        if(pocoes > 0){
            vida = Math.min(vida + 30, vidaMaxima);
            pocoes--;
            return true;
        }
        return false;
    }

    public boolean estaVivo(){
        return vida > 0;
    }

    // restaura vida e poções (não é um setter livre: só volta ao estado inicial)
    public void restaurar(){
        vida = vidaMaxima;
        pocoes = 2;
    }
}
