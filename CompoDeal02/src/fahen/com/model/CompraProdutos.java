package fahen.com.model;

public class CompraProdutos {
    private Integer idCompraProdt;
    private Integer compraId;          // chave estrangeira para compra_prod
    private Integer produtoId;         // chave estrangeira para produto
    private Integer estoqueAnterior;
    private Integer quantidade;
    private Double total;
    private Double valorUnitario;

    // Getters e Setters
    public Integer getIdCompraProdt() { return idCompraProdt; }
    public void setIdCompraProdt(Integer idCompraProdt) { this.idCompraProdt = idCompraProdt; }

    public Integer getCompraId() { return compraId; }
    public void setCompraId(Integer compraId) { this.compraId = compraId; }

    public Integer getProdutoId() { return produtoId; }
    public void setProdutoId(Integer produtoId) { this.produtoId = produtoId; }

    public Integer getEstoqueAnterior() { return estoqueAnterior; }
    public void setEstoqueAnterior(Integer estoqueAnterior) { this.estoqueAnterior = estoqueAnterior; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }

    public Double getValorUnitario() { return valorUnitario; }
    public void setValorUnitario(Double valorUnitario) { this.valorUnitario = valorUnitario; }
}