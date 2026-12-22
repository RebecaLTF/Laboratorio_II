package lista_03.questao08;

public class Main {
    //soma o faturamento da sessão
    public static double faturamento(Ingresso[] sessao, boolean terca){
        double total = 0;
        for(Ingresso i : sessao){
            total += i.calcularPreco(terca);
        }
        return total;
    }
    
	public static void main(String[] args) {
	    //assento inválido
	    try{
	        new Ingresso("Duna", "K5");
	    } catch(IllegalArgumentException e){
	        System.out.println("Erro: " + e.getMessage());
	    }
	    
	    //documento inválido
	    try{
	        new MeiaEntrada("Duna", "A1", "vizinho");
	    } catch(IllegalArgumentException e){
	        System.out.println("Erro: " + e.getMessage());
	    }
	    
	    Ingresso[] sessao = new Ingresso[6];
	    sessao[0] = new Ingresso("Duna", "F12");
	    sessao[1] = new Ingresso("Duna", "F13");
	    sessao[2] = new MeiaEntrada("Duna", "A1", "estudante");
	    sessao[3] = new Ingresso3D("Duna", "B5");
	    sessao[4] = new Ingresso3D("Duna", "B6");
	    sessao[5] = new IngressoIMAX("Duna", "C10");
	    
	    System.out.println("\n=== Preço base: R$ " + Ingresso.getPrecoBase() + " ===");
	    System.out.printf("Faturamento de sábado: R$ %.2f%n", faturamento(sessao, false));
	    System.out.printf("Faturamento da terça promocional: R$ %.2f%n", faturamento(sessao, true));
	    
	    Ingresso.setPrecoBase(35.00);
	    
	    System.out.println("\n=== Preço base: R$ " + Ingresso.getPrecoBase() + " ===");
	    System.out.printf("Faturamento de sábado: R$ %.2f%n", faturamento(sessao, false));
	    System.out.printf("Faturamento da terça promocional: R$ %.2f%n", faturamento(sessao, true));
	}
}
