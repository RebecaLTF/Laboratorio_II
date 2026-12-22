package lista_03.questao01;

public class Main {
    //mostra o tempo de cada entregador e anuncia quem deve entregar
    public static void atender(Entregador[] equipe, double distanciaKm){
        System.out.println("\n=== Pedido a " + distanciaKm + " km ===");
        Entregador melhor = null;
        double menorTempo = 0;
        
        for(Entregador e : equipe){
            double tempo = e.tempoEstimado(distanciaKm);
            if(tempo < 0){
                System.out.println(e.getNome() + " (" + e.meio() + "): fora do alcance");
            } else{
                System.out.println(e.getNome() + " (" + e.meio() + "): " + tempo + " min");
                if(melhor == null || tempo < menorTempo){
                    melhor = e;
                    menorTempo = tempo;
                }
            }
        }
        
        if(melhor == null){
            System.out.println("Nenhum entregador consegue fazer esta entrega");
        } else{
            System.out.println("Quem deve entregar: " + melhor.getNome() + " (" + melhor.meio() + ")");
        }
    }
    
	public static void main(String[] args) {
	    Entregador[] equipe = new Entregador[4];
	    
	    equipe[0] = new Entregador("Hiorrana", 10);
	    equipe[1] = new Ciclista("Rebeca", 25);
	    equipe[2] = new Motoboy("Vivian", 40);
	    equipe[3] = new Drone("Ana Luiza", 15);
	    
	    atender(equipe, 3);
	    atender(equipe, 12);
	}
}
