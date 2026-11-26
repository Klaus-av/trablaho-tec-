public class Main {
    public static void main(String[] args) {
        Veiculo[] veiculos = {
            new Carro("Audi", "A3", 120, 2024, 5, false),
            new Mota("Honda", "CB500F", 100, 2023)
        };

        for (Veiculo veiculo : veiculos) {
            System.out.println("--- " + veiculo.getClass().getSimpleName() + " ---");
            veiculo.apresentar();
            veiculo.mover();
            veiculo.modoAcelerar();
            veiculo.parado();
            System.out.println();
        }
    }
}
