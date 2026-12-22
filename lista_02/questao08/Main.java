package lista_02.questao08;

public class Main {
    public static void main(String[] args) {
	    Treino[] semana = new Treino[5];

	    //semana de treinos válidos
	    TreinoCorrida corridaLeve = new TreinoCorrida("Corrida leve", 30, 3, 5.0);
	    TreinoCorrida corridaLonga = new TreinoCorrida("Corrida longa", 90, 4, 12.0);

	    semana[0] = corridaLeve;
	    semana[1] = new TreinoMusculacao("Peito e tríceps", 60, 4, 4, 12);
	    semana[2] = corridaLonga;
	    semana[3] = new TreinoMusculacao("Pernas", 70, 5, 5, 10);
	    semana[4] = new Treino("Alongamento", 20, 1);

	    //três treinos inválidos
	    try{
	        new Treino("", 30, 3);
	    } catch(IllegalArgumentException e){
	        System.out.println("Erro: " + e.getMessage());
	    }

	    try{
	        new TreinoCorrida("Corrida", 30, 3, 0);
	    } catch(IllegalArgumentException e){
	        System.out.println("Erro: " + e.getMessage());
	    }

	    try{
	        new TreinoMusculacao("Costas", 50, 3, 4, 40);
	    } catch(IllegalArgumentException e){
	        System.out.println("Erro: " + e.getMessage());
	    }

	    //resumo da semana
	    System.out.println("\n=== RESUMO DA SEMANA ===");
	    double total = 0;
	    for(Treino t : semana){
	        System.out.printf("%s - %d min - %.1f kcal%n", t.getNome(), t.getDuracaoMinutos(), t.calcularCalorias());
	        total += t.calcularCalorias();
	    }
	    System.out.printf("Total de calorias: %.1f kcal%n", total);

	    //pace das corridas (método que só existe em TreinoCorrida)
	    System.out.println("\n=== PACE DAS CORRIDAS ===");
	    System.out.printf("%s: %.2f min/km%n", corridaLeve.getNome(), corridaLeve.pace());
	    System.out.printf("%s: %.2f min/km%n", corridaLonga.getNome(), corridaLonga.pace());
	}
}
