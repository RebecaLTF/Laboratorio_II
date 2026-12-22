package lista_02.questao01;

public class RoboGarcom extends Robo{
    private int pedidosEntregues; // começa em 0

    public RoboGarcom(String nome){
        super(nome);
    }

    public void setPedidosEntregues(int pedidosEntregues){
        this.pedidosEntregues = pedidosEntregues;
    }

    public int getPedidosEntregues(){
        return pedidosEntregues;
    }

    public void servir(String prato){
        if(getBateria() >= 10){
            pedidosEntregues++;
            setBateria(getBateria() - 10);
            System.out.println(getNome() + " serviu " + prato + " | bateria: " + getBateria() + "% | pedidos: " + pedidosEntregues);
        } else{
            System.out.println("Bateria fraca, voltando para a base");
        }
    }
}
