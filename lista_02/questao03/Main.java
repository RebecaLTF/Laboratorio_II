package lista_02.questao03;

public class Main {
    public static void main(String[] args) {
	    Guitarra guitarra = new Guitarra("Guitarra", false, 3, 10); //10 cordas vira 6
	    Bateria bateria = new Bateria("Bateria", false, 8, 3);

	    Instrumento[] banda = {guitarra, bateria};

	    //printa o estado de cada um
	    System.out.println("=== Estado inicial ===");
	    for(Instrumento i : banda){
	        System.out.println(i.getNome() + " | afinado: " + i.getAfinado() + " | volume: " + i.getVolume());
	    }
	    System.out.println("Número de cordas da guitarra: " + guitarra.getNumeroCordas());

	    //solo falha: guitarra desafinada (e volume 3)
	    System.out.println("\n=== Solo sem afinar ===");
	    guitarra.solo();

	    //afina a banda
	    guitarra.afinar();
	    bateria.afinar();

	    //solo falha: afinada, mas volume 3 não passa de 5
	    System.out.println("\n=== Solo afinada, volume 3 ===");
	    guitarra.solo();

	    //volume inválido: imprime a mensagem e não altera nada
	    System.out.println("\n=== Volume inválido ===");
	    guitarra.setVolume(15);
	    System.out.println("Volume continua: " + guitarra.getVolume());

	    //volume válido: o solo funciona
	    guitarra.setVolume(8);
	    System.out.println("\n=== Solo afinada, volume 8 ===");
	    guitarra.solo();

	    //virada de bateria: 8 -> 10 -> continua em 10
	    System.out.println("\n=== Virada de bateria ===");
	    bateria.viradaDeBateria();
	    System.out.println("Volume da bateria: " + bateria.getVolume());
	    bateria.viradaDeBateria();
	    System.out.println("Volume da bateria: " + bateria.getVolume() + " (limite)");
	}
}
