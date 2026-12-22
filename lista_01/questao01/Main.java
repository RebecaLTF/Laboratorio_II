public class Main {
    public static void main(String[] args){
	    Heroi heroi1 = new Heroi("Kael", "Mago", 7, 80);
	    Heroi heroi2 = new Heroi("Maria", "Assassina", 34, 72);
	    
		System.out.println("\n=== FICHA ===");
		System.out.println("Nome: " + heroi1.nome + " | Classe: " + heroi1.classe + " | Nível: " + heroi1.nivel + " | Vida: " + heroi1.vida);
		
        System.out.println("\n=== FICHA ===");
		System.out.println("Nome: " + heroi2.nome + " | Classe: " + heroi2.classe + " | Nível: " + heroi2.nivel + " | Vida: " + heroi2.vida);
	    
	}
}
