package lista_03.questao07;

public class Main {
    public static void main(String[] args) {
	    Criatura[] arena = new Criatura[6];
	    
	    arena[0] = new CriaturaFogo("criatura1", 200, 40);
	    arena[1] = new CriaturaFogo("criatura2", 200, 30);
	    arena[2] = new CriaturaAgua("criatura3", 200, 40);
	    arena[3] = new CriaturaAgua("criatura4", 200, 30);
	    arena[4] = new CriaturaPlanta("criatura5", 200, 40);
	    arena[5] = new CriaturaPlanta("criatura6", 200, 30);
	    
	    //torneio: todas atacam todas uma vez
	    System.out.println("=== LOG DE BATALHA ===");
	    for(Criatura a : arena){
	        for(Criatura b : arena){
	            if(a != b){
	                a.atacar(b);
	            }
	        }
	    }
	    
	    //ranking por vida restante (ordenação do maior para o menor)
	    for(int i = 0; i < arena.length - 1; i++){
	        for(int j = 0; j < arena.length - 1 - i; j++){
	            if(arena[j].getVida() < arena[j + 1].getVida()){
	                Criatura temp = arena[j];
	                arena[j] = arena[j + 1];
	                arena[j + 1] = temp;
	            }
	        }
	    }
	    
	    System.out.println("\n=== RANKING FINAL ===");
	    for(int i = 0; i < arena.length; i++){
	        System.out.println((i + 1) + "º " + arena[i].getNome() + " - vida: " + arena[i].getVida());
	    }
	    
	}
}
