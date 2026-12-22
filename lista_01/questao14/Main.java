package lista_01.questao14;

public class Main {
    public static void main(String[] args) {
        TempoSpeedrun recorde = new TempoSpeedrun(7, 4, 92);
        System.out.println("Recorde: " + recorde.getFormatado());

        // três tentativas
        TempoSpeedrun t1 = new TempoSpeedrun(7, 10, 500);  // mais lento
        TempoSpeedrun t2 = new TempoSpeedrun(7, 3, 850);   // mais rápido
        TempoSpeedrun t3 = new TempoSpeedrun(7, 4, 92);    // empate

        TempoSpeedrun[] tentativas = {t1, t2, t3};
        for (int i = 0; i < tentativas.length; i++) {
            System.out.println("Tentativa " + (i + 1) + ": " + tentativas[i].getFormatado()
                    + (tentativas[i].bateuRecorde(recorde) ? " - NOVO RECORDE!" : " - não bateu o recorde"));
        }

        // tempo inválido: 05:72.000
        System.out.println();
        try {
            TempoSpeedrun invalido = new TempoSpeedrun(5, 72, 0);
            System.out.println("Criado: " + invalido.getFormatado());
        } catch (IllegalArgumentException e) {
            System.out.println("Tempo 05:72.000 inválido: " + e.getMessage());
        }
    }
}
