package lista_03.questao04;

public class NotificacaoSMS extends Notificacao{
    //construtor
    public NotificacaoSMS(String destinatario, String mensagem){
        super(destinatario, mensagem);
    }
    
    //método sobrescrito
    @Override
    public boolean enviar(){
        if(getMensagem().length() > 160){
            System.out.println("SMS muito longo");
            return false;
        }
        System.out.println("[SMS] para " + getDestinatario() + ": " + getMensagem());
        registrarEnvio();
        return true;
    }
}
