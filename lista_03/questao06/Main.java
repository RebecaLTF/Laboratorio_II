package lista_03.questao06;

import java.util.Random;

public class Main {
    private static String[] selecoes = {"Brasil", "Argentina", "França", "Alemanha", "Japão"};
    
    //sorteia uma figurinha (10% de chance de ser brilhante)
    public static Figurinha sortear(Random r){
        int numero = r.nextInt(30) + 1;
        String jogador = "Jogador " + numero;
        String selecao = selecoes[numero % 5]; //o mesmo número sempre dá a mesma seleção
        
        if(r.nextInt(100) < 10){
            return new FigurinhaBrilhante(numero, jogador, selecao);
        }
        return new Figurinha(numero, jogador, selecao);
    }
    
    //abre 4 pacotinhos de 5 figurinhas
    public static void abrirPacotinhos(Album album, Random r){
        for(int p = 1; p <= 4; p++){
            for(int i = 0; i < 5; i++){
                album.colar(sortear(r));
            }
        }
    }
    
	public static void main(String[] args) {
	    Random r = new Random();
	    Album ana = new Album();
	    Album beto = new Album();
	    
	    abrirPacotinhos(ana, r);
	    abrirPacotinhos(beto, r);
	    
	    System.out.println("=== ÁLBUM DA ANA ===");
	    ana.imprimir();
	    System.out.println("\n=== ÁLBUM DO BETO ===");
	    beto.imprimir();
	    
	    ana.trocar(beto);
	    
	    System.out.println("\n=== DEPOIS DA TROCA ===");
	    System.out.println("\n--- Ana ---");
	    ana.imprimir();
	    System.out.println("\n--- Beto ---");
	    beto.imprimir();
	    
	    System.out.printf("%nAna: %.1f%% completo%n", ana.percentualCompleto());
	    System.out.printf("Beto: %.1f%% completo%n", beto.percentualCompleto());
	    
	    //teste do == contra o equals
	    Figurinha fig1 = new Figurinha(7, "Camila", "Brasil");
	    Figurinha fig2 = new Figurinha(7, "Camila", "Brasil");
	    System.out.println("\nfig1 == fig2: " + (fig1 == fig2));
	    System.out.println("fig1.equals(fig2): " + fig1.equals(fig2));
	    
	}
}
