package fahen.com.model;

public class EncomendaProduto {
    private Integer idEncoProd;
    private Integer encomendaId;   // chave estrangeira para Encomenda
    private Integer produtoId;     // chave estrangeira para Produto
    private Double vlrUnitario;
    private Integer quantidade;
    private Double vlrTotal;

    // Getters e Setters
    public Integer getIdEncoProd() { return idEncoProd; }
    public void setIdEncoProd(Integer idEncoProd) { this.idEncoProd = idEncoProd; }

    public Integer getEncomendaId() { return encomendaId; }
    public void setEncomendaId(Integer encomendaId) { this.encomendaId = encomendaId; }

    public Integer getProdutoId() { return produtoId; }
    public void setProdutoId(Integer produtoId) { this.produtoId = produtoId; }

    public Double getVlrUnitario() { return vlrUnitario; }
    public void setVlrUnitario(Double vlrUnitario) { this.vlrUnitario = vlrUnitario; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

    public Double getVlrTotal() { return vlrTotal; }
    public void setVlrTotal(Double vlrTotal) { this.vlrTotal = vlrTotal; }
}