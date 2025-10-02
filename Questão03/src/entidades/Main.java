package entidades;

public class Main {
    public static void main(String[] args) {
        Fornecedor fornecedor1 = new Fornecedor(
            "Carlos Emanuel",
            "Rua das Flores, 123",
            "99999-9999",
            5000.0,
            1200.0
        );

        fornecedor1.exibirInfoFornecedor();

        // Alterando valores para testar setters
        fornecedor1.setValorDivida(3000.0);
        System.out.println("\n--- Após atualizar dívida ---");
        fornecedor1.exibirInfoFornecedor();
    }
}
