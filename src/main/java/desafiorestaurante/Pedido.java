package desafiorestaurante;

public class Pedido {
    String descricao;
    double valorUnitario;
    int quantidade;

    public Pedido(String descricao, double valorUnitario, int quantidade) {
        this.descricao = descricao;
        this.valorUnitario = valorUnitario;
        this.quantidade = quantidade;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getValorUnitario() {
        return valorUnitario;
    }

    public int getQuantidade() {
        return quantidade;
    }
    
    public double calcularTotalItem(){
        return this.valorUnitario * this.quantidade;
    }
}
