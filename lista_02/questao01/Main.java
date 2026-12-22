package lista_02.questao01;

public class Main {
    public static void main(String[] args) {
        RoboAspirador robo1 = new RoboAspirador("Artemis");
        RoboGarcom robo2 = new RoboGarcom("R2");

        System.out.println("=== Aspirador trabalhando ===");
        while(robo1.getBateria() >= 10){
            robo1.limpar("sala");
        }
        robo1.limpar("sala"); //bateria fraca: mostra a mensagem

        System.out.println("\n=== Garçom trabalhando ===");
        while(robo2.getBateria() >= 10){
            robo2.servir("lasanha");
        }
        robo2.servir("lasanha"); //bateria fraca: mostra a mensagem

        robo1.carregar();
        robo2.carregar();

        System.out.println("\n=== Status após recarregar ===");
        System.out.println(robo1.status());
        System.out.println(robo2.status());

        /** RESPOSTA:
         * RoboAspirador consegue chamar carregar() porque herda esse método de Robo
         * (extends) e ele é public. O atributo bateria é private em Robo, mas isso não
         * atrapalha: carregar() é executado dentro de Robo, então tem acesso a ele. */
    }
}
