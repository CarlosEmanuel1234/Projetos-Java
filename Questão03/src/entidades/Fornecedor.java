package entidades;

public class Fornecedor extends Pessoa {
    private double valorCredito;
    private double valorDivida;

    // Construtor
    public Fornecedor(String nome, String endereco, String telefone, double valorCredito, double valorDivida) {
        super(nome, endereco, telefone); // chama construtor da classe Pessoa
        this.valorCredito = valorCredito;
        this.valorDivida = valorDivida;
    }

    // Getters e Setters
    public double getValorCredito() {
        return valorCredito;
    }

    public void setValorCredito(double valorCredito) {
        this.valorCredito = valorCredito;
    }

    public double getValorDivida() {
        return valorDivida;
    }

    public void setValorDivida(double valorDivida) {
        this.valorDivida = valorDivida;
    }

    // Método específico
    public double obterSaldo() {
        return valorCredito - valorDivida;
    }

    // Mostrar informações do fornecedor
    public void exibirInfoFornecedor() {
        super.exibirInfo(); // aproveita método da classe Pessoa
        System.out.println("Valor de Crédito: " + valorCredito);
        System.out.println("Valor da Dívida: " + valorDivida);
        System.out.println("Saldo Disponível: " + obterSaldo());
    }
}
