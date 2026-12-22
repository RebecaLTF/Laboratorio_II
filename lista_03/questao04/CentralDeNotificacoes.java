package lista_03.questao04;

public class CentralDeNotificacoes {
    public void dispararTodas(Notificacao[] fila){
        int certas = 0;
        int falhas = 0;
        
        for(Notificacao n : fila){
            if(n.enviar()){
                certas++;
            } else{
                falhas++;
            }
        }
        
        System.out.println("\nDeram certo: " + certas);
        System.out.println("Falharam: " + falhas);
    }
}
