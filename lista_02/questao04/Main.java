package lista_02.questao04;

public class Main {
    public static void main(String[] args) {
        Lanche[] mesa = new Lanche[3];

        mesa[0] = new Combo("X-Burger Combo", 20.0, 'M');
        mesa[1] = new LancheVegano("Vegano", 18.0);
        mesa[2] = new LancheMonstro("Monstro", 25.0, 3);

        double total = 0;

        System.out.println("=== COMANDA ===");
        for(Lanche lanche : mesa){
            System.out.println(lanche.descricao());
            total += lanche.calcularPreco();
        }
        System.out.printf("TOTAL: R$ %.2f%n", total);
	}
}
