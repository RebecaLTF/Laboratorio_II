package lista_03.questao08;

public class Ingresso {
    private String filme;
    private String assento;
    protected static double precoBase = 30.0;
    
    //construtor
    public Ingresso(String filme, String assento){
        setFilme(filme);
        setAssento(assento);
    }
    
    //setters
    public void setFilme(String filme){
        this.filme = filme;
    }
    
    public void setAssento(String assento){
        //formato: uma letra de A a J e um número de 1 a 20 (ex: F12)
        if(assento == null || assento.length() < 2 || assento.length() > 3){
            throw new IllegalArgumentException("Assento inválido: use uma letra de A a J e um número de 1 a 20");
        }
        char letra = assento.charAt(0);
        if(letra < 'A' || letra > 'J'){
            throw new IllegalArgumentException("Assento inválido: a letra deve ir de A a J");
        }
        int numero;
        try{
            numero = Integer.parseInt(assento.substring(1));
        } catch(NumberFormatException e){
            throw new IllegalArgumentException("Assento inválido: depois da letra deve vir um número");
        }
        if(numero < 1 || numero > 20){
            throw new IllegalArgumentException("Assento inválido: o número deve ir de 1 a 20");
        }
        this.assento = assento;
    }
    
    public static void setPrecoBase(double novoPreco){
        precoBase = novoPreco;
    }
    
    //getters
    public String getFilme(){
        return filme;
    }
    
    public String getAssento(){
        return assento;
    }
    
    public static double getPrecoBase(){
        return precoBase;
    }
    
    //métodos
    public double calcularPreco(){
        return precoBase;
    }
    
    public double calcularPreco(boolean tercaPromocional){
        double preco = calcularPreco();
        if(tercaPromocional){
            preco = preco * 0.5;
        }
        return preco;
    }
}
