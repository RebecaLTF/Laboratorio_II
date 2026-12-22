package lista_01.questao02;

public class Heroi {
    String nome;
    String classe;
    int nivel;
    int vida;
    
    Heroi(){
        nome = "Sem nome";
        classe = "Sem classe";
        nivel = 0;
        vida = 0;
    }
    
    Heroi(String nome, String classe, int nivel, int vida){
        this.nome = nome;
        this.classe = classe;
        this.nivel = nivel;
        this.vida = vida;
    }
}
