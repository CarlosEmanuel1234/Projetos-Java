package entidades;

public class Moto extends Veiculo {
    private int cilindradas;

    // Construtor
    public Moto(String marca, String modelo, int cilindradas) {
        super(marca, modelo);
        this.cilindradas = cilindradas;
    }

    public int getCilindradas() {
        return cilindradas;
    }

    public void setCilindradas(int cilindradas) {
        this.cilindradas = cilindradas;
    }

    // Sobrescreve exibirInfo
    @Override
    public void exibirInfo() {
        System.out.println("Moto - Marca: " + getMarca() + 
                           ", Modelo: " + getModelo() + 
                           ", Cilindradas: " + cilindradas);
    }
}
