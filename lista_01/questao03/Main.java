package lista_01.questao03;

public class Main {
    public static void main(String[] args){
        Bau bau = new Bau();
        System.out.println("item     = " + bau.item);      // null
        System.out.println("moedas   = " + bau.moedas);    // 0
        System.out.println("raridade = " + bau.raridade);  // 0.0
        System.out.println("trancado = " + bau.trancado);  // false
        

        Bau bauPerdido = null;
        if (bauPerdido != null){
            System.out.println(bauPerdido.item);
        } 
        else{
            System.out.println("Nenhum baú encontrado nesta sala");
        }
    }
}

// 1. Valores padrão atribuídos pelo Java ao criar o baú vazio:
// item (String): null | moedas (int): 0 | raridade (double): 0.0 | trancado (boolean): false

// 2. Exceção ao tentar acessar bauPerdido.item sendo null:
// Ocorre uma java.lang.NullPointerException, pois a variável não aponta para nenhum objeto na memória.

