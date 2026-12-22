package lista_02.questao05;

public class Main {
    public static void main(String[] args) {
        Midia[] midias = new Midia[4];

        midias[0] = new Filme("Interestelar", 2014, 10, 169);
        midias[1] = new Filme("Matrix", 1999, 14, 136);
        midias[2] = new Serie("Stranger Things", 2016, 14, 4, 9, 50);
        midias[3] = new Serie("Dark", 2017, 16, 3, 8, 55);

        int totalMinutos = 0;

        for (Midia midia : midias) {
            System.out.println(midia);
            totalMinutos += midia.duracaoTotalMinutos();
        }

        int horas = totalMinutos / 60;
        int minutos = totalMinutos % 60;
        System.out.println("\nTempo total: " + horas + "h " + minutos + "min");

        int limite = 16 * 60 * 2; // 1920 minutos
        if (totalMinutos <= limite) {
            System.out.println("A maratona cabe no fim de semana.");
        } else {
            System.out.println("A maratona NÃO cabe no fim de semana.");
        }
    }
}
