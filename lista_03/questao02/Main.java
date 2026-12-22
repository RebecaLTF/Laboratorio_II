package lista_03.questao02;

public class Main {
    public static void main(String[] args) {
	    Mago[] magos = new Mago[3];
	    
	    magos[0] = new Mago("Rebeca");
	    magos[1] = new MagoDeFogo("Nicollas");
	    magos[2] = new MagoDeGelo("Ana Luiza");
	    
	    for(Mago m : magos){
	        System.out.println("\n=== " + m.getNome() + " ===");
	        m.lancarFeitico();
	        m.lancarFeitico("Dragão");
	        m.lancarFeitico("Dragão", 2);
	        System.out.println("Mana restante: " + m.getMana());
	    }
	    
	    //teste de mana insuficiente
	    System.out.println("\n=== Teste de mana insuficiente ===");
	    Mago cansado = new Mago("Cansado");
	    cansado.lancarFeitico("Troll", 3); //45
	    cansado.lancarFeitico("Troll", 3); //45
	    cansado.lancarFeitico("Troll", 3); //só restam 10: falha
	    System.out.println("Mana restante: " + cansado.getMana());
	}
}
