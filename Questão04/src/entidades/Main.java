package entidades;

public class Main {
    public static void main(String[] args) {
        // Criando array de Veiculo (polimorfismo)
        Veiculo[] veiculos = new Veiculo[3];

        veiculos[0] = new Carro("Toyota", "Corolla", 4);
        veiculos[1] = new Moto("Honda", "CB500", 500);
        veiculos[2] = new Carro("Ford", "Ka", 2);

        // Percorrendo o array
        for (Veiculo v : veiculos) {
            v.exibirInfo(); // polimorfismo: chama o método correto
        }
    }
}
