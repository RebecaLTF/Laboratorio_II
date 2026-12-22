package lista_03.questao04;

public class NotificacaoPush extends Notificacao {
    private String nomeDoApp;
    
    //construtor
    public NotificacaoPush(String destinatario, String mensagem, String nomeDoApp){
        super(destinatario, mensagem);
        setNomeDoApp(nomeDoApp);
    }
    
    //setter
    public void setNomeDoApp(String nomeDoApp){
        this.nomeDoApp = nomeDoApp;
    }
    
    //getter
    public String getNomeDoApp(){
        return nomeDoApp;
    }
    
    //método sobrescrito
    @Override
    public boolean enviar(){
        String texto = getMensagem();
        if(texto.length() > 50){
            texto = texto.substring(0, 47) + "..."; //47 + 3 = 50 caracteres
        }
        System.out.println("[Push - " + nomeDoApp + "] para " + getDestinatario() + ": " + texto);
        registrarEnvio();
        return true;
    }
}
