package lista_03.questao05;

public class Mochila {
    private Item[] itens = new Item[6];
    private double limiteKg = 20;
    private int quantidade = 0;
    
    //getters
    public Item[] getItens(){
        return itens;
    }
    
    public int getQuantidade(){
        return quantidade;
    }
    
    public double pesoAtual(){
        double total = 0;
        for(int i = 0; i < quantidade; i++){
            total += itens[i].getPeso();
        }
        return total;
    }
    
    //método
    public boolean guardar(Item item){
        if(quantidade >= itens.length){
            System.out.println("Mochila cheia, recusou " + item.getNome());
            return false;
        }
        if(pesoAtual() + item.getPeso() > limiteKg){
            System.out.println("Peso excedido, recusou " + item.getNome());
            return false;
        }
        itens[quantidade] = item;
        quantidade++;
        return true;
    }
}
