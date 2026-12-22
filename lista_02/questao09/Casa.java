package lista_02.questao09;

public class Casa {
    private Dispositivo[] dispositivos;
    
    //construtor
    public Casa(Dispositivo[] dispositivos){
        setDispositivos(dispositivos);
    }
    
    //setter
    public void setDispositivos(Dispositivo[] dispositivos){
        this.dispositivos = dispositivos;
    }
    
    //getter
    public Dispositivo[] getDispositivos(){
        return dispositivos;
    }
    
    //métodos
    public void modoCinema(){
        for(Dispositivo d : dispositivos){
            if(d instanceof Lampada){
                Lampada l = (Lampada) d;
                l.ligar();
                l.setBrilho(20);
                l.setCor("azul");
            } else if(d instanceof ArCondicionado){
                ArCondicionado ar = (ArCondicionado) d;
                ar.ligar();
                ar.setTemperatura(22);
            } else if(d instanceof CaixaDeSom){
                d.desligar();
            }
        }
    }
    
    public void modoFesta(){
        for(Dispositivo d : dispositivos){
            if(d instanceof Lampada){
                Lampada l = (Lampada) d;
                l.ligar();
                l.setBrilho(100);
                l.setCor("roxo");
            } else if(d instanceof CaixaDeSom){
                CaixaDeSom caixa = (CaixaDeSom) d;
                caixa.ligar();
                caixa.setVolume(9);
                caixa.setMusicaAtual("Dancing Queen");
            } else if(d instanceof ArCondicionado){
                ArCondicionado ar = (ArCondicionado) d;
                ar.ligar();
                ar.setTemperatura(18);
            }
        }
    }
    
    public void desligarTudo(){
        for(Dispositivo d : dispositivos){
            d.desligar();
        }
    }
    
    public void mostrarStatus(){
        for(Dispositivo d : dispositivos){
            System.out.println(d.status());
        }
    }
}
