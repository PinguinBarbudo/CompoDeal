package fahen.com.model;

public class VendaProdutos {
    private Integer idVendaProd;
    private Integer vendaId;        // chave estrangeira para Venda
    private Integer produtoId;      // chave estrangeira para Produto
    private Double valorUnitario;
    private Integer quantidade;
    private Double total;

    // Getters e Setters
    public Integer getIdVendaProd() { return idVendaProd; }
    public void setIdVendaProd(Integer idVendaProd) { this.idVendaProd = idVendaProd; }

    public Integer getVendaId() { return vendaId; }
    public void setVendaId(Integer vendaId) { this.vendaId = vendaId; }

    public Integer getProdutoId() { return produtoId; }
    public void setProdutoId(Integer produtoId) { this.produtoId = produtoId; }

    public Double getValorUnitario() { return valorUnitario; }
    public void setValorUnitario(Double valorUnitario) { this.valorUnitario = valorUnitario; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }
}