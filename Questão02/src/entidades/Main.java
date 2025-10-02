package entidades;

public class Main {
    public static void main(String[] args) {
        // Usando construtor padrão
        Pessoa p1 = new Pessoa();
        p1.setNome("Carlos");
        p1.setEndereco("Rua A, 123");
        p1.setTelefone("99999-9999");

        // Usando construtor com nome
        Pessoa p2 = new Pessoa("Ana");

        // Usando construtor completo
        Pessoa p3 = new Pessoa("João", "Av. Central, 456", "88888-8888");

        // Exibindo os dados
        p1.exibirDados();
        System.out.println("--------------");
        p2.exibirDados();
        System.out.println("--------------");
        p3.exibirDados();
    }
}
