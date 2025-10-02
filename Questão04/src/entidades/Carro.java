package entidades;

public class Carro extends Veiculo {
    private int quantidadePortas;

    // Construtor
    public Carro(String marca, String modelo, int quantidadePortas) {
        super(marca, modelo); // chama construtor da superclasse
        this.quantidadePortas = quantidadePortas;
    }

    public int getQuantidadePortas() {
        return quantidadePortas;
    }

    public void setQuantidadePortas(int quantidadePortas) {
        this.quantidadePortas = quantidadePortas;
    }

    // Sobrescreve exibirInfo
    @Override
    public void exibirInfo() {
        System.out.println("Carro - Marca: " + getMarca() + 
                           ", Modelo: " + getModelo() + 
                           ", Portas: " + quantidadePortas);
    }
}
