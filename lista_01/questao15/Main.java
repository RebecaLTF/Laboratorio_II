package lista_01.questao15;

public class Main {
    public static void main(String[] args) {
	    //lutador inválido
	    try{
	        new Lutador("Trapaceiro", 100, 99, 10);
	    } catch(IllegalArgumentException e){
	        System.out.println("Erro: " + e.getMessage() + "\n");
	    }
	    
	    Lutador[] lutadores = new Lutador[4];
	    lutadores[0] = new Lutador("Rebeca", 120, 15, 8);
	    lutadores[1] = new Lutador("Nicollas", 100, 12, 12);
	    lutadores[2] = new Lutador("Ester", 140, 18, 6);
	    lutadores[3] = new Lutador("Equilibrado"); //construtor só com nome
	    
	    Arena arena = new Arena(lutadores);
	    Lutador campeao = arena.torneio();
	    
	    System.out.println("\n=== CAMPEÃO ===");
	    System.out.println("ID: " + campeao.getId());
	    System.out.println("Nome: " + campeao.getNome());
	    System.out.println("Vida: " + campeao.getVida() + "/" + campeao.getVidaMaxima());
	    System.out.println("Ataque: " + campeao.getAtaque() + " | Defesa: " + campeao.getDefesa());
	    System.out.println("Poções restantes: " + campeao.getPocoes());
	}
}
