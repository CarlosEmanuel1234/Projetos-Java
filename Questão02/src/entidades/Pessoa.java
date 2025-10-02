package entidades;

public class Pessoa {
    // Atributos privados (encapsulamento)
    private String nome;
    private String endereco;
    private String telefone;

    // Construtor padrão (sem parâmetros)
    public Pessoa() {
        this.nome = "";
        this.endereco = "";
        this.telefone = "";
    }

    // Construtor com apenas nome
    public Pessoa(String nome) {
        this.nome = nome;
        this.endereco = "";
        this.telefone = "";
    }

    // Construtor com todos os atributos
    public Pessoa(String nome, String endereco, String telefone) {
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;
    }

    // Getters e Setters (seletores e modificadores)
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    // Método para exibir os dados
    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Endereço: " + endereco);
        System.out.println("Telefone: " + telefone);
    }
}
