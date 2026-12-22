package lista_03.questao04;

public class Notificacao {
    private String destinatario;
    private String mensagem;
    private static int totalEnviadas = 0;
    
    //construtor
    public Notificacao(String destinatario, String mensagem){
        setDestinatario(destinatario);
        setMensagem(mensagem);
    }
    
    //setters
    public void setDestinatario(String destinatario){
        if(destinatario == null || destinatario.trim().isEmpty()){
            throw new IllegalArgumentException("O destinatário não pode ser vazio");
        }
        this.destinatario = destinatario;
    }
    
    public void setMensagem(String mensagem){
        if(mensagem == null || mensagem.trim().isEmpty()){
            throw new IllegalArgumentException("A mensagem não pode ser vazia");
        }
        this.mensagem = mensagem;
    }
    
    //getters
    public String getDestinatario(){
        return destinatario;
    }
    
    public String getMensagem(){
        return mensagem;
    }
    
    public static int getTotalEnviadas(){
        return totalEnviadas;
    }
    
    //conta uma notificação enviada com sucesso
    protected static void registrarEnvio(){
        totalEnviadas++;
    }
    
    //método
    public boolean enviar(){
        System.out.println("Notificação para " + destinatario + ": " + mensagem);
        registrarEnvio();
        return true;
    }
}
