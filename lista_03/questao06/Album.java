package lista_03.questao06;

public class Album {
    private Figurinha[] coladas = new Figurinha[30];
    private int qtdColadas = 0;
    private Figurinha[] repetidas = new Figurinha[50];
    private int qtdRepetidas = 0;
    
    //getters
    public int getQtdColadas(){
        return qtdColadas;
    }
    
    public int getQtdRepetidas(){
        return qtdRepetidas;
    }
    
    //verifica se o álbum já tem a figurinha (usa equals)
    public boolean contem(Figurinha f){
        for(int i = 0; i < qtdColadas; i++){
            if(coladas[i].equals(f)){
                return true;
            }
        }
        return false;
    }
    
    //métodos
    public boolean colar(Figurinha f){
        if(contem(f)){
            if(qtdRepetidas < repetidas.length){
                repetidas[qtdRepetidas] = f;
                qtdRepetidas++;
            }
            return false;
        }
        coladas[qtdColadas] = f;
        qtdColadas++;
        return true;
    }
    
    public double percentualCompleto(){
        return qtdColadas * 100.0 / 30;
    }
    
    //remove uma repetida e "puxa" as seguintes para trás
    private void removerRepetida(int indice){
        for(int j = indice; j < qtdRepetidas - 1; j++){
            repetidas[j] = repetidas[j + 1];
        }
        repetidas[qtdRepetidas - 1] = null;
        qtdRepetidas--;
    }
    
    public void trocar(Album outro){
        //minhas repetidas que faltam no outro álbum
        for(int i = qtdRepetidas - 1; i >= 0; i--){
            if(!outro.contem(repetidas[i])){
                outro.colar(repetidas[i]);
                removerRepetida(i);
            }
        }
        //repetidas do outro que faltam no meu álbum
        for(int i = outro.qtdRepetidas - 1; i >= 0; i--){
            if(!contem(outro.repetidas[i])){
                colar(outro.repetidas[i]);
                outro.removerRepetida(i);
            }
        }
    }
    
    public void imprimir(){
        System.out.println("Coladas (" + qtdColadas + "/30):");
        for(int i = 0; i < qtdColadas; i++){
            System.out.println("  " + coladas[i]);
        }
        System.out.println("Repetidas (" + qtdRepetidas + "):");
        for(int i = 0; i < qtdRepetidas; i++){
            System.out.println("  " + repetidas[i]);
        }
    }
}
