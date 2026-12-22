package lista_02.questao10;

public class Agente {
    private static int contador = 0;
    private int id;
    private String codinome;
    private int nivelAcesso;
    private int missoesConcluidas;
    
    //construtor
    public Agente(String codinome, int nivelAcesso){
        setCodinome(codinome);
        setNivelAcesso(nivelAcesso);
        contador++;
        id = contador;
        missoesConcluidas = 0;
    }
    
    //setters
    public void setCodinome(String codinome){
        if(codinome == null || codinome.length() < 3 || codinome.length() > 12){
            throw new IllegalArgumentException("O codinome deve ter de 3 a 12 letras");
        }
        for(int i = 0; i < codinome.length(); i++){
            if(!Character.isLetter(codinome.charAt(i))){
                throw new IllegalArgumentException("O codinome deve ter apenas letras, sem espaços");
            }
        }
        this.codinome = codinome;
    }
    
    public void setNivelAcesso(int nivelAcesso){
        if(nivelAcesso < 1 || nivelAcesso > 5){
            throw new IllegalArgumentException("O nível de acesso deve estar entre 1 e 5");
        }
        this.nivelAcesso = nivelAcesso;
    }
    
    //getters
    public int getId(){
        return id;
    }
    
    public String getCodinome(){
        return codinome;
    }
    
    public int getNivelAcesso(){
        return nivelAcesso;
    }
    
    public int getMissoesConcluidas(){
        return missoesConcluidas;
    }
    
    //métodos
    public double chanceDeSucesso(Missao m){
        double chance = 0.4 + 0.1 * nivelAcesso;
        if(m.getDificuldade() > nivelAcesso){
            chance -= 0.1 * (m.getDificuldade() - nivelAcesso);
        }
        return chance;
    }
    
    public void concluirMissao(){
        missoesConcluidas++;
    }
}
