//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Carro_Eletrico carro_eletrico = new Carro_Eletrico("BYD");
        carro_eletrico.dirigir_autonomo("pindamonhogaba");
        carro_eletrico.recarregar();
    }
}