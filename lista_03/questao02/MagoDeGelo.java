package lista_03.questao02;

public class MagoDeGelo extends Mago {
    //construtor
    public MagoDeGelo(String nome){
        super(nome);
    }
    
    //método sobrescrito
    @Override
    public void lancarFeitico(String alvo, int intensidade){
        if(intensidade < 1 || intensidade > 3){
            System.out.println("Intensidade inválida (use de 1 a 3)");
            return;
        }
        if(gastarMana(15 * intensidade)){
            System.out.println(getNome() + " congela " + alvo + " por " + intensidade + " turnos");
        }
    }
}
