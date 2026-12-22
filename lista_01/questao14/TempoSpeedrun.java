package lista_01.questao14;

public class TempoSpeedrun {
    private int minutos, segundos, milissegundos;

    // construtor chama os setters: a validação vale também na criação
    public TempoSpeedrun(int minutos, int segundos, int milissegundos) {
        setMinutos(minutos);
        setSegundos(segundos);
        setMilissegundos(milissegundos);
    }

    // getters
    public int getMinutos() {
        return minutos;
    }

    public int getSegundos() {
        return segundos;
    }

    public int getMilissegundos() {
        return milissegundos;
    }

    // setters validados: valor inválido lança exceção (não é ignorado em silêncio)
    public void setMinutos(int minutos) {
        if (minutos < 0) {
            throw new IllegalArgumentException("Minutos não pode ser negativo (recebido: " + minutos + ")");
        }
        this.minutos = minutos;
    }

    public void setSegundos(int segundos) {
        if (segundos < 0 || segundos > 59) {
            throw new IllegalArgumentException("Segundos deve estar entre 0 e 59 (recebido: " + segundos + ")");
        }
        this.segundos = segundos;
    }

    public void setMilissegundos(int milissegundos) {
        if (milissegundos < 0 || milissegundos > 999) {
            throw new IllegalArgumentException("Milissegundos deve estar entre 0 e 999 (recebido: " + milissegundos + ")");
        }
        this.milissegundos = milissegundos;
    }

    // métodos
    public String getFormatado() {
        // retorna o tempo como mm:ss.SSS
        return String.format("%02d:%02d.%03d", minutos, segundos, milissegundos);
    }

    // true só se este tempo for MENOR que o recorde (empate não conta)
    public boolean bateuRecorde(TempoSpeedrun recorde) {
        return emMilissegundos() < recorde.emMilissegundos();
    }

    // método de apoio
    private long emMilissegundos() {
        return minutos * 60000L + segundos * 1000L + milissegundos;
    }
}
