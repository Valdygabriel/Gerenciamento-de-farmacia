public class Medicamento {
    public String nome;
    public String fabricante;
    public double preco;
    public int quantidadeEstoque;

    public Medicamento(String nome, String fabricante, double preco, int quantidadeEstoque) {
        this.nome = nome;
        this.fabricante = fabricante;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public void vender(int quantidade) {
        if (quantidade <= quantidadeEstoque) {
            quantidadeEstoque -= quantidade;
            System.out.println("Venda realizada com sucesso!");
        } else {
            System.out.println("Quantidade em estoque insuficiente.");
        }
    }
}