package fahen.com.model;

public class InsumoProduto {
    private Integer idInsProd;
    private Integer produtoId;   // chave estrangeira para Produto
    private Integer insumoId;    // chave estrangeira para Insumo
    private Double vlrInsumo;
    private Double totalGasto;
    private Double custoTotal;

    // Getters e Setters
    public Integer getIdInsProd() { return idInsProd; }
    public void setIdInsProd(Integer idInsProd) { this.idInsProd = idInsProd; }

    public Integer getProdutoId() { return produtoId; }
    public void setProdutoId(Integer produtoId) { this.produtoId = produtoId; }

    public Integer getInsumoId() { return insumoId; }
    public void setInsumoId(Integer insumoId) { this.insumoId = insumoId; }

    public Double getVlrInsumo() { return vlrInsumo; }
    public void setVlrInsumo(Double vlrInsumo) { this.vlrInsumo = vlrInsumo; }

    public Double getTotalGasto() { return totalGasto; }
    public void setTotalGasto(Double totalGasto) { this.totalGasto = totalGasto; }

    public Double getCustoTotal() { return custoTotal; }
    public void setCustoTotal(Double custoTotal) { this.custoTotal = custoTotal; }
}