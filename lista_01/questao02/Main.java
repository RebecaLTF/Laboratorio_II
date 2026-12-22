package lista_01.questao02;

public class Main {
    public static void main(String[] args){
		Heroi h1 = new Heroi("Kael", "Mago", 7, 80);
		Heroi h2 = h1;
		
		h2.vida -= 30;
		
		System.out.println("Vida de heroi1: " + h1.vida + " (também levou o golpe? "+ (h1.vida == 50) + ")");
		
		Heroi h3 = new Heroi("Kael", "Mago", 7, 80);
		
		System.out.println("heroi1 == heroi2: " + (h1 == h2)); // true
        System.out.println("heroi1 == heroi3: " + (h1 == h3)); // false
	}
}
