package lista_03.questao10;

public class Main {
    public static void main(String[] args) {
	    //frota com 6 veículos
	    VeiculoCompartilhado[] frota = new VeiculoCompartilhado[6];
	    frota[0] = new Patinete(80);          //V001
	    frota[1] = new Patinete(15);          //V002 (bateria baixa)
	    frota[2] = new BicicletaEletrica(90); //V003
	    frota[3] = new BicicletaEletrica(70); //V004
	    frota[4] = new CarroEletrico(100);    //V005
	    frota[5] = new CarroEletrico(30);     //V006 (abaixo de 40%)
	    
	    Central central = new Central(frota);
	    
	    //dois usuários: um com CNH e outro sem
	    Usuario hiorrana = new Usuario("Rebeca", true);
	    Usuario ana = new Usuario("Ana Clara", false);
	    hiorrana.recarregar(100.00);
	    ana.recarregar(10.00);
	    
	    //aluguéis válidos
	    System.out.println("=== ALUGUÉIS VÁLIDOS ===");
	    central.alugar(hiorrana, "V001", 20);               //sem cupom
	    central.alugar(hiorrana, "V003", 30, "PRIMEIRA");   //com cupom
	    central.alugar(ana, "V004", 20, "NOITE");     //com cupom
	    central.alugar(hiorrana, "V005", 40);               //carro (hiorrana tem CNH)
	    
	    //aluguéis inválidos
	    System.out.println("\n=== ALUGUÉIS INVÁLIDOS ===");
	    central.alugar(ana, "V005", 10);              //carro sem CNH
	    central.alugar(ana, "V001", 20);              //saldo insuficiente
	    try{
	        central.alugar(hiorrana, "V001", 10, "VERAO");  //cupom inexistente
	    } catch(IllegalArgumentException e){
	        System.out.println("Erro: " + e.getMessage());
	    }
	    
	    //mais barato para 30 minutos
	    VeiculoCompartilhado barato = central.maisBarato(30);
	    System.out.println("\nMais barato para 30 min: " + barato.getCodigo());
	    
	    //recarrega todos os carros elétricos (instanceof e casting)
	    System.out.println("\n=== RECARREGANDO CARROS ===");
	    for(VeiculoCompartilhado v : central.getFrota()){
	        if(v instanceof CarroEletrico){
	            CarroEletrico carro = (CarroEletrico) v;
	            carro.carregar();
	            System.out.println(carro.getCodigo() + " carregado");
	        }
	    }
	    
	    //relatório final
	    System.out.println("\n=== RELATÓRIO DA FROTA ===");
	    for(VeiculoCompartilhado v : central.getFrota()){
	        System.out.println(v);
	    }
	    
	    System.out.println("\n=== SALDOS ===");
	    System.out.printf("%s: R$ %.2f%n", hiorrana.getNome(), hiorrana.getSaldo());
	    System.out.printf("%s: R$ %.2f%n", ana.getNome(), ana.getSaldo());
	}
}
