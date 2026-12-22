package lista_03.questao03;

public class Estudio {
    private Colaborador[] equipe;
    
    //construtor
    public Estudio(Colaborador[] equipe){
        setEquipe(equipe);
    }
    
    //setter
    public void setEquipe(Colaborador[] equipe){
        this.equipe = equipe;
    }
    
    //getter
    public Colaborador[] getEquipe(){
        return equipe;
    }
    
    //métodos (sem instanceof: o polimorfismo escolhe o cálculo certo)
    public double folhaTotal(){
        double total = 0;
        for(Colaborador c : equipe){
            total += c.calcularPagamento();
        }
        return total;
    }
    
    public Colaborador maisBemPago(){
        Colaborador melhor = equipe[0];
        for(Colaborador c : equipe){
            if(c.calcularPagamento() > melhor.calcularPagamento()){
                melhor = c;
            }
        }
        return melhor;
    }
}
