public abstract class Veiculo implements EstadoVeiculo {
    private final String marca, modelo;
    private final int velocidade, ano;

    public Veiculo(String marca, String modelo, int velocidade, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidade = velocidade;
        this.ano = ano;
    }

    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getVelocidade() { return velocidade; }
    public int getAno() { return ano; }

    public void mover() {
        System.out.println("O veículo iniciou a marcha.");
    }

    public void parado() {
        System.out.println("O veículo encontra-se parado.");
    }

    public abstract void modoAcelerar();

    public void apresentar() {
        System.out.printf("Marca: %s%nModelo: %s%nAno: %d%nVelocidade indicada: %d km/h%n",
                marca, modelo, ano, velocidade);
    }
}
