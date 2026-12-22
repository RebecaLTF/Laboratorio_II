package lista_02.questao10;

public class Main {
    public static void main(String[] args) {
	    Agencia agencia = new Agencia();
	    
	    //4 agentes de tipos diferentes
	    agencia.cadastrar(new Hacker("Pixel", 4, "Java"));
	    agencia.cadastrar(new MestreDoDisfarce("Camaleao", 3, 2));
	    agencia.cadastrar(new Piloto("Turbo", 3, "Helicoptero"));
	    agencia.cadastrar(new Agente("Sombra", 2));
	    
	    //agente inválido
	    try{
	        agencia.cadastrar(new Hacker("Jo Ao", 3, "C"));
	    } catch(IllegalArgumentException e){
	        System.out.println("Erro ao cadastrar: " + e.getMessage());
	    }
	    
	    //6 missões variadas
	    Missao[] missoes = new Missao[6];
	    missoes[0] = new Missao("Cofre Suiço", "invasao", 4);
	    missoes[1] = new Missao("Embaixada", "infiltracao", 3);
	    missoes[2] = new Missao("Fuga de Paris", "fuga", 5);
	    missoes[3] = new Missao("Servidor Central", "invasao", 2);
	    missoes[4] = new Missao("Gala Secreta", "infiltracao", 4);
	    missoes[5] = new Missao("Resgate Aereo", "fuga", 3);
	    
	    System.out.println("\n=== MISSÕES ===");
	    for(Missao m : missoes){
	        agencia.executar(m);
	    }
	    
	    agencia.imprimirRanking();
	}
}
