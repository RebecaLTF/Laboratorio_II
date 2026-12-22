package lista_02.questao07;

public class Main {
    public static void main(String[] args) {
	    Veiculo[] pista = new Veiculo[4];

	    //cada construtor imprime uma linha: veja a ordem de execução
	    System.out.println("--- Criando Veiculo ---");
	    pista[0] = new Veiculo("Bicicleta");
	    System.out.println("--- Criando Carro ---");
	    pista[1] = new Carro("Fusca", "Azul");
	    System.out.println("--- Criando CarroDeCorrida ---");
	    pista[2] = new CarroDeCorrida("Ferrari", "Vermelha", 7, true);
	    System.out.println("--- Criando CarroDeCorrida ---");
	    pista[3] = new CarroDeCorrida("Lotus", "Verde", 12, false);

	    //5 rodadas de aceleração
	    for(int i = 1; i <= 5; i++){
	        System.out.println("\n=== Rodada " + i + " ===");
	        for(Veiculo v : pista){
	            v.acelerar();
	            System.out.println(v.getModelo() + ": " + v.getVelocidade() + " km/h");
	        }
	    }

	    //descobre o vencedor
	    Veiculo vencedor = pista[0];
	    for(Veiculo v : pista){
	        if(v.getVelocidade() > vencedor.getVelocidade()){
	            vencedor = v;
	        }
	    }

	    System.out.println("\nVencedor: " + vencedor.getModelo() + " com " + vencedor.getVelocidade() + " km/h");
	    System.out.println("Veículos na pista: " + Veiculo.getVeiculosNaPista());
	}
}
