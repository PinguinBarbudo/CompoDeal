package fahen.com.model;

public class CompraIns {
    private Integer idCompra;
    private String dataCompra;
    private Integer fornecedorId;
    private Double total;
    private Integer formaPagamentoId;
    private Integer parcelas;
    private Double valorParcela;
    private String status;
    private byte[] observacao; // armazenado como BLOB

    // Getters e Setters
    public Integer getIdCompra() { return idCompra; }
    public void setIdCompra(Integer idCompra) { this.idCompra = idCompra; }

    public String getDataCompra() { return dataCompra; }
    public void setDataCompra(String dataCompra) { this.dataCompra = dataCompra; }

    public Integer getFornecedorId() { return fornecedorId; }
    public void setFornecedorId(Integer fornecedorId) { this.fornecedorId = fornecedorId; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }

    public Integer getFormaPagamentoId() { return formaPagamentoId; }
    public void setFormaPagamentoId(Integer formaPagamentoId) { this.formaPagamentoId = formaPagamentoId; }

    public Integer getParcelas() { return parcelas; }
    public void setParcelas(Integer parcelas) { this.parcelas = parcelas; }

    public Double getValorParcela() { return valorParcela; }
    public void setValorParcela(Double valorParcela) { this.valorParcela = valorParcela; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public byte[] getObservacao() { return observacao; }
    public void setObservacao(byte[] observacao) { this.observacao = observacao; }
}