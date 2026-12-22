package lista_03.questao09;

public class Main {
    //cria os 8 inimigos (novos a cada teste)
    public static Inimigo[] criarInimigos(){
        Inimigo[] inimigos = new Inimigo[8];
        inimigos[0] = new Goblin("Goblin 1");
        inimigos[1] = new Goblin("Goblin 2");
        inimigos[2] = new Morcego("Morcego 1");
        inimigos[3] = new Ogro("Ogro 1", 10);
        inimigos[4] = new Morcego("Morcego 2");
        inimigos[5] = new Goblin("Goblin 3");
        inimigos[6] = new Ogro("Ogro 2", 10);
        inimigos[7] = new Morcego("Morcego 3");
        return inimigos;
    }
    
	public static void main(String[] args) {
	    //combinação 1: arqueira + canhão + gelo
	    Torre[] defesa1 = new Torre[3];
	    defesa1[0] = new TorreArqueira("Arqueira", 100);
	    defesa1[1] = new TorreCanhao("Canhão", 150);
	    defesa1[2] = new TorreGelo("Gelo", 120);
	    
	    //combinação 2: três canhões
	    Torre[] defesa2 = new Torre[3];
	    defesa2[0] = new TorreCanhao("Canhão 1", 150);
	    defesa2[1] = new TorreCanhao("Canhão 2", 150);
	    defesa2[2] = new TorreCanhao("Canhão 3", 150);
	    
	    System.out.println("=== Defesa 1: arqueira + canhão + gelo ===");
	    new Fase(defesa1, criarInimigos()).rodarOnda(10);
	    
	    System.out.println("\n=== Defesa 2: três canhões ===");
	    new Fase(defesa2, criarInimigos()).rodarOnda(10);
	}
}
