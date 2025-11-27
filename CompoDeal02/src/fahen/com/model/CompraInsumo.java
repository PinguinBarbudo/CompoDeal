package fahen.com.model;

public class CompraInsumo {
    private Integer idCompraInsumo;
    private Integer compraId;           // chave estrangeira para compra_ins
    private Integer insumoId;           // chave estrangeira para insumo
    private Integer estoqueAnterior;
    private Integer quantidade;
    private Double total;
    private Double valorUnitario;

    // Getters e Setters
    public Integer getIdCompraInsumo() { return idCompraInsumo; }
    public void setIdCompraInsumo(Integer idCompraInsumo) { this.idCompraInsumo = idCompraInsumo; }

    public Integer getCompraId() { return compraId; }
    public void setCompraId(Integer compraId) { this.compraId = compraId; }

    public Integer getInsumoId() { return insumoId; }
    public void setInsumoId(Integer insumoId) { this.insumoId = insumoId; }

    public Integer getEstoqueAnterior() { return estoqueAnterior; }
    public void setEstoqueAnterior(Integer estoqueAnterior) { this.estoqueAnterior = estoqueAnterior; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }

    public Double getValorUnitario() { return valorUnitario; }
    public void setValorUnitario(Double valorUnitario) { this.valorUnitario = valorUnitario; }
}