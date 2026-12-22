package lista_03.questao10;

public class Central {
    private VeiculoCompartilhado[] frota;
    
    //construtor
    public Central(VeiculoCompartilhado[] frota){
        setFrota(frota);
    }
    
    //setter
    public void setFrota(VeiculoCompartilhado[] frota){
        this.frota = frota;
    }
    
    //getter
    public VeiculoCompartilhado[] getFrota(){
        return frota;
    }
    
    //procura o veículo pelo código
    public VeiculoCompartilhado buscar(String codigo){
        for(VeiculoCompartilhado v : frota){
            if(v.getCodigo().equals(codigo)){
                return v;
            }
        }
        return null;
    }
    
    //aluguel sem cupom
    public boolean alugar(Usuario u, String codigo, int minutos){
        return alugar(u, codigo, minutos, null);
    }
    
    //aluguel com cupom (cupom inexistente lança exceção antes de cobrar)
    public boolean alugar(Usuario u, String codigo, int minutos, String cupom){
        VeiculoCompartilhado v = buscar(codigo);
        if(v == null){
            System.out.println("Veículo " + codigo + " não encontrado");
            return false;
        }
        if(!v.podeAlugar()){
            System.out.println(codigo + " não pode ser alugado agora (indisponível ou bateria baixa)");
            return false;
        }
        if(v instanceof CarroEletrico && !u.getTemCNH()){
            System.out.println(u.getNome() + " não tem CNH para alugar um carro");
            return false;
        }
        
        double tarifa;
        if(cupom == null){
            tarifa = v.calcularTarifa(minutos);
        } else{
            tarifa = v.calcularTarifa(minutos, cupom);
        }
        
        if(!u.pagar(tarifa)){
            System.out.printf("%s não tem saldo para pagar R$ %.2f%n", u.getNome(), tarifa);
            return false;
        }
        
        v.consumirBateria(minutos);
        System.out.printf("%s alugou %s por %d min: R$ %.2f%n", u.getNome(), codigo, minutos, tarifa);
        return true;
    }
    
    public VeiculoCompartilhado maisBarato(int minutos){
        VeiculoCompartilhado melhor = null;
        for(VeiculoCompartilhado v : frota){
            if(v.podeAlugar()){
                if(melhor == null || v.calcularTarifa(minutos) < melhor.calcularTarifa(minutos)){
                    melhor = v;
                }
            }
        }
        return melhor;
    }
}
