package lista_02.questao06;

public class Main {
    //tenta alimentar todos os dinossauros do parque
    public static void horaDaComida(Dinossauro[] parque, String alimento){
        System.out.println("\n=== Hora da comida: " + alimento + " ===");
        for(Dinossauro d : parque){
            d.comer(alimento);
        }
    }

    public static void main(String[] args) {
        Dinossauro[] parque = new Dinossauro[3];

        parque[0] = new TRex("Rex", 8.0, 90);
        parque[1] = new Velociraptor("Blue", 0.5, 60, 3);
        parque[2] = new Triceratops("Tri", 6.0, 80);

        horaDaComida(parque, "carne");
        horaDaComida(parque, "plantas");
        horaDaComida(parque, "carne"); //de novo: mostra que a fome nunca fica abaixo de 0

        System.out.println("\n=== Situação final ===");
        for(Dinossauro d : parque){
            System.out.println(d.rugir() + " | Fome: " + d.getFome());
        }
    }
}
