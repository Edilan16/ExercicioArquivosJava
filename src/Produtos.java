public class Produtos {
    private String nome;
    private Double preco;
    private Integer quantidade;

    public Produtos() {
    }

    public Produtos(String nome, Double preco, Integer quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public double calcularPreco(){
        return preco *quantidade;
    }

    @Override
    public String toString() {
        return "nome: "+nome + " preço: " + preco+ " quantidade: "+quantidade+ " valor total: "+calcularPreco()+'\n';

    }
}

