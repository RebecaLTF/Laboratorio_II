package lista_03.questao03;

public class Main {
    public static void main(String[] args) {
	    Colaborador[] equipe = new Colaborador[5];
	    
	    equipe[0] = new Colaborador("Hiorrana", 5000.00);
	    equipe[1] = new Programador("Vivian", 4000.00, 30);
	    equipe[2] = new Artista("Rebeca", 3500.00, 12);
	    equipe[3] = new Estagiario("Emilly", 1800.00, 20);
	    equipe[4] = new Programador("Yasmin", 4500.00, 50);
	    
	    //tentativa inválida
	    try{
	        new Programador("Radrykson", 900.00, 10);
	    } catch(IllegalArgumentException e){
	        System.out.println("Erro ao cadastrar: " + e.getMessage());
	    }
	    
	    Estudio estudio = new Estudio(equipe);
	    
	    System.out.println("\n=== FOLHA DO MÊS ===");
	    for(Colaborador c : estudio.getEquipe()){
	        System.out.println(c);
	    }
	    System.out.printf("%nFolha total: R$ %.2f%n", estudio.folhaTotal());
	    System.out.println("Mais bem pago: " + estudio.maisBemPago().getNome());
	}
}
