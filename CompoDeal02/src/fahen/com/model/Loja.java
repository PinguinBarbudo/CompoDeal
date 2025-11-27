package fahen.com.model;

public class Loja {
    private Integer idItem;
    private Integer produtoId;       // chave estrangeira para Produto
    private Integer qtdDisponivel;
    private Double vlrVenda;
    private Integer qtdCritica;

    // Getters e Setters
    public Integer getIdItem() { return idItem; }
    public void setIdItem(Integer idItem) { this.idItem = idItem; }

    public Integer getProdutoId() { return produtoId; }
    public void setProdutoId(Integer produtoId) { this.produtoId = produtoId; }

    public Integer getQtdDisponivel() { return qtdDisponivel; }
    public void setQtdDisponivel(Integer qtdDisponivel) { this.qtdDisponivel = qtdDisponivel; }

    public Double getVlrVenda() { return vlrVenda; }
    public void setVlrVenda(Double vlrVenda) { this.vlrVenda = vlrVenda; }

    public Integer getQtdCritica() { return qtdCritica; }
    public void setQtdCritica(Integer qtdCritica) { this.qtdCritica = qtdCritica; }
}