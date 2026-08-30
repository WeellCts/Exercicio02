public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, Proff!");
        String nomeProduto = "PlayStation5";
        double precoUnitario = 3700;
        int quantidadeEstoque = 4;
        boolean disponibilidade = true;

        System.out.println("=== FICHA DO PRODUTO ===");
        System.out.println("Nome: " + nomeProduto);
        System.out.println("Preço Unitário: R$ " + precoUnitario);
        System.out.println("Quantidade em Estoque: " + quantidadeEstoque);
        System.out.println("Disponível para venda: " + disponibilidade);
    }
}
