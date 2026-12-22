package lista_01.questao06;

public class Nave {
    String nome;
    double combustivel;
    double x, y; //base fica em (0,0)
    
    boolean mover(double dx, double dy){
        double distanciaPercorrida = Math.sqrt(Math.pow(dx,2) + Math.pow(dy,2));
        if(combustivel < distanciaPercorrida){
            return false;
        } else{
            x += dx;
            y += dy;
            combustivel -= distanciaPercorrida;
            return true;
        }
    }
    
    double distanciaDaBase(){
        double basex = 0;
        double basey = 0;
        double distancia = Math.sqrt(Math.pow(x - basex, 2) + Math.pow(y - basey, 2));
        return distancia;
    }
    
    void abastecer(double litros){
        combustivel += litros;
    }
    
    String relatorio(){
        return "Nome: " + nome + "\n" +
        "Posição: (" + x + ", " + y +")\n" +
        "Combustível: " + String.format("%.2f", combustivel) + " Litros\n" +
        "Distancia da base: " + String.format("%.2f", distanciaDaBase()) + "\n";
    }
}
