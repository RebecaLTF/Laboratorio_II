package lista_01.questao05;

public class PetVirtual {
    String nome;
    int fome, energia, felicidade;

    // Define a fome garantindo que o valor permaneça sempre entre 0 e 100
    public void setFome(int fome) {
        if (fome < 0) {
            this.fome = 0; // Impede valores negativos
        } else if (fome > 100) {
            this.fome = 100; // Impede que ultrapasse o limite máximo
        } else {
            this.fome = fome;
        }
    }

    public void setEnergia(int energia) {
        if (energia < 0) {
            this.energia = 0;
        } else if (energia > 100) {
            this.energia = 100;
        } else {
            this.energia = energia;
        }
    }

    public void setFelicidade(int felicidade) {
        if (felicidade < 0) {
            this.felicidade = 0;
        } else if (felicidade > 100) {
            this.felicidade = 100;
        } else {
            this.felicidade = felicidade;
        }
    }

    // Alimenta o pet: reduz a fome e recupera um pouco de energia
    void comer() {
        setFome(fome - 30);      // Reutiliza o setter para não ficar menor que 0
        setEnergia(energia + 10); // Reutiliza o setter para não passar de 100
    }

    // Faz o pet brincar: aumenta a felicidade, mas gasta energia e dá fome
    void brincar() {
        setFelicidade(felicidade + 25);
        setEnergia(energia - 20);
        setFome(fome + 15);
    }

    // Coloca o pet para dormir: restaura toda a energia, mas aumenta a fome
    void dormir() {
        setEnergia(100);
        setFome(fome + 20);
        
    }

    String humor() {
        if (fome > 70) {
            return "Faminto";
        } else if (energia < 20) {
            return "Exausto";
        } else if (felicidade > 60) {
            return "Feliz";
        } else {
            return "Entediado";
        }
    }
}
