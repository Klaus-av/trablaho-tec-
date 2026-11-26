public class Carro extends Veiculo {
    private final int numeroPortas;
    private final boolean descapotavel;

    public Carro(String marca, String modelo, int velocidade, int ano,
                 int numeroPortas, boolean descapotavel) {
        super(marca, modelo, velocidade, ano);
        this.numeroPortas = numeroPortas;
        this.descapotavel = descapotavel;
    }

    public int getNumeroPortas() { return numeroPortas; }
    public boolean isDescapotavel() { return descapotavel; }

    @Override
    public void modoAcelerar() {
        System.out.println("O condutor utiliza o pedal do acelerador.");
    }

    @Override
    public void apresentar() {
        super.apresentar();
        System.out.println("Portas: " + numeroPortas);
        System.out.println("Descapotável: " + (descapotavel ? "Sim" : "Não"));
    }
}
