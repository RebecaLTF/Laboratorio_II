package lista_03.questao05;

public class Main {
    public static void main(String[] args) {
	    Mochila mochila = new Mochila();
	    
	    mochila.guardar(new Arma("Espada", 5.0, 30));
	    mochila.guardar(new Arma("Machado", 6.0, 40));
	    mochila.guardar(new Pocao("Poção de vida", 0.5, 50));
	    mochila.guardar(new Mapa("Mapa da Ilha", 0.2, "Ilha Perdida"));
	    mochila.guardar(new Mapa("Mapa da Caverna", 0.2, "Caverna Escura"));
	    mochila.guardar(new Pocao("Poção de mana", 0.5, 20));
	    mochila.guardar(new Arma("Martelo", 15.0, 60)); //recusado: mochila cheia/peso
	    
	    //1. usa todos os itens em um único laço
	    System.out.println("\n=== Usando todos os itens ===");
	    for(int i = 0; i < mochila.getQuantidade(); i++){
	        mochila.getItens()[i].usar();
	    }
	    
	    //2. instanceof e casting
	    System.out.println("\n=== Afiando armas e marcando mapas ===");
	    for(int i = 0; i < mochila.getQuantidade(); i++){
	        Item item = mochila.getItens()[i];
	        if(item instanceof Arma){
	            Arma a = (Arma) item;
	            a.afiar();
	        } else if(item instanceof Mapa){
	            Mapa m = (Mapa) item;
	            m.marcarTesouro(10, 20);
	        }
	    }
	    
	    //3. teste do erro de compilação
	    Item i = new Arma("Adaga", 1.0, 15);
	    // i.afiar(); // ERRO DE COMPILAÇÃO: cannot find symbol
	    //                symbol:   method afiar()
	    //                location: variable i of type Item
	    
	    //4. cast errado tratado com try/catch
	    Item pocao = new Pocao("Poção misteriosa", 0.5, 10);
	    try{
	        Arma errada = (Arma) pocao;
	        errada.afiar();
	    } catch(ClassCastException e){
	        System.out.println("\nErro de cast: " + e.getMessage());
	    }
	}
}
