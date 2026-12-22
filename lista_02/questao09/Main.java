package lista_02.questao09;

public class Main {
    public static void main(String[] args) {
	    Dispositivo[] lista = new Dispositivo[5];
	    
	    lista[0] = new Lampada("Lâmpada da sala", 50, "branco");
	    lista[1] = new Lampada("Lâmpada do quarto", 70, "amarelo");
	    lista[2] = new ArCondicionado("Ar da sala", 24);
	    lista[3] = new CaixaDeSom("Caixa da sala", 5, "nenhuma");
	    lista[4] = new Dispositivo("Ventilador");
	    
	    Casa casa = new Casa(lista);
	    
	    System.out.println("=== Estado inicial ===");
	    casa.mostrarStatus();
	    
	    casa.modoCinema();
	    System.out.println("\n=== Modo cinema ===");
	    casa.mostrarStatus();
	    
	    casa.modoFesta();
	    System.out.println("\n=== Modo festa ===");
	    casa.mostrarStatus();
	    
	    casa.desligarTudo();
	    System.out.println("\n=== Tudo desligado ===");
	    casa.mostrarStatus();
	}
}
