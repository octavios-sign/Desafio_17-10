public class Carro_Eletrico implements Recarregavel, Autonomia{

    public String modelo;

    public Carro_Eletrico(String modelo){
        this.modelo = modelo;
    }

    @Override
    public void dirigir_autonomo(String destino) {
        System.out.println( modelo + " está dirigindo autononamente para " + destino);
    }

    @Override
    public void recarregar() {
        System.out.println("o modelo: "+ modelo + " está carregando por " + TEMPO_MAX + " minutos.");
    }
}
