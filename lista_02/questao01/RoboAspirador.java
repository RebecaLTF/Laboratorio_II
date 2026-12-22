package lista_02.questao01;

public class RoboAspirador extends Robo{
    private int sujeiraColetada; // começa em 0

    public RoboAspirador(String nome){
        super(nome);
    }

    public void setSujeiraColetada(int sujeiraColetada){
        this.sujeiraColetada = sujeiraColetada;
    }

    public int getSujeiraColetada(){
        return sujeiraColetada;
    }

    public void limpar(String comodo){
        if(getBateria() >= 10){
            sujeiraColetada += 50;
            setBateria(getBateria() - 15); // o setter já impede bateria negativa
            System.out.println(getNome() + " limpou " + comodo + " | bateria: " + getBateria() + "% | sujeira: " + sujeiraColetada + " g");
        } else{
            System.out.println("Bateria fraca, voltando para a base");
        }
    }
}
