public class Mota extends Veiculo {
    public Mota(String marca, String modelo, int velocidade, int ano) {
        super(marca, modelo, velocidade, ano);
    }

    @Override
    public void modoAcelerar() {
        System.out.println("O condutor roda o punho do acelerador.");
    }
}
