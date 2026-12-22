package lista_03.questao08;

public class MeiaEntrada extends Ingresso {
    private String tipoDocumento;
    
    //construtor
    public MeiaEntrada(String filme, String assento, String tipoDocumento){
        super(filme, assento);
        setTipoDocumento(tipoDocumento);
    }
    
    //setter
    public void setTipoDocumento(String tipoDocumento){
        if(tipoDocumento == null || !(tipoDocumento.equals("estudante")
                || tipoDocumento.equals("professor") || tipoDocumento.equals("idoso"))){
            throw new IllegalArgumentException("Documento deve ser estudante, professor ou idoso");
        }
        this.tipoDocumento = tipoDocumento;
    }
    
    //getter
    public String getTipoDocumento(){
        return tipoDocumento;
    }
    
    //método sobrescrito
    @Override
    public double calcularPreco(){
        return super.calcularPreco() / 2;
    }
}
