package lista_03.questao04;

public class Main {
    public static void main(String[] args) {
	    //e-mail inválido
	    try{
	        new NotificacaoEmail("joaosemarroba.com", "Olá!", "Teste");
	    } catch(IllegalArgumentException e){
	        System.out.println("Erro ao criar e-mail: " + e.getMessage());
	    }
	    
	    //SMS com mais de 160 caracteres
	    String textoLongo = "Texto muito longo ".repeat(12);
	    
	    Notificacao[] fila = new Notificacao[6];
	    fila[0] = new Notificacao("Rebeca", "aaaa");
	    fila[1] = new NotificacaoPush("Marcelly", "Sua entrega saiu para o endereço informado no pedido de hoje", "Delivery");
	    fila[2] = new NotificacaoPush("Julio", "Promoção relâmpago!", "Loja");
	    fila[3] = new NotificacaoEmail("julio@email.com", "Sua fatura chegou", "Fatura");
	    fila[4] = new NotificacaoSMS("99999-0000", "Seu código é 1234");
	    fila[5] = new NotificacaoSMS("98888-1111", textoLongo);
	    
	    System.out.println("\n=== DISPARANDO ===");
	    CentralDeNotificacoes central = new CentralDeNotificacoes();
	    central.dispararTodas(fila);
	    
	    System.out.println("Total enviadas (static): " + Notificacao.getTotalEnviadas());
	}
}
