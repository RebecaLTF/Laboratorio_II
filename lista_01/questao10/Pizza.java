package lista_01.questao10;

public class Pizza {
    String sabor;
    char tamanho; // P, M ou G
    boolean bordaRecheada;
    
    //construtores
    public Pizza(){
        this("Mussarela", 'M', false);
        //this.sabor = "Mussarela";
        //this.tamanho = 'M';
        //this.bordaRecheada = false;
    }
    
    public Pizza(String sabor){
        this(sabor, 'M', false);
        //this.sabor = sabor;
        //this.tamanho = 'M';
        //this.bordaRecheada = false;
    }
    
    public Pizza(String sabor, char tamanho, boolean bordaRecheada){
        this.sabor = sabor;
        this.tamanho = tamanho;
        this.bordaRecheada = bordaRecheada;
    }
    
    double calcularPreco(){
        double preco = 0;
        if(tamanho == 'P'){
            preco = 30.0;
        }else if (tamanho == 'M'){
            preco = 40.0;
        } else{
            preco = 55.0;
        }
        
        if(bordaRecheada){
            preco += 8.0;
        }
        
        return preco;
    }
}
