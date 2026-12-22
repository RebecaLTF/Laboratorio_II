package lista_03.questao04;

public class NotificacaoEmail extends Notificacao{
    private String assunto;
    
    //construtor
    public NotificacaoEmail(String destinatario, String mensagem, String assunto){
        super(destinatario, mensagem);
        if(!destinatario.contains("@")){
            throw new IllegalArgumentException("O e-mail do destinatário deve conter @");
        }
        setAssunto(assunto);
    }
    
    //setter
    public void setAssunto(String assunto){
        this.assunto = assunto;
    }
    
    //getter
    public String getAssunto(){
        return assunto;
    }
    
    //método sobrescrito
    @Override
    public boolean enviar(){
        System.out.println("[E-mail] para " + getDestinatario() + " | Assunto: " + assunto
            + " | " + getMensagem());
        registrarEnvio();
        return true;
    }
}
