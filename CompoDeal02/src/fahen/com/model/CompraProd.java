package fahen.com.model;

public class CompraProd {
    private Integer idCompraProd;
    private String dataCompra;
    private Integer fornecedorId;
    private Double total;
    private String formaPagamento;
    private Integer parcelas;
    private Double valorParcelas;
    private String status;
    private byte[] observacao; // armazenado como BLOB

    // Getters e Setters
    public Integer getIdCompraProd() { return idCompraProd; }
    public void setIdCompraProd(Integer idCompraProd) { this.idCompraProd = idCompraProd; }

    public String getDataCompra() { return dataCompra; }
    public void setDataCompra(String dataCompra) { this.dataCompra = dataCompra; }

    public Integer getFornecedorId() { return fornecedorId; }
    public void setFornecedorId(Integer fornecedorId) { this.fornecedorId = fornecedorId; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }

    public String getFormaPagamento() { return formaPagamento; }
    public void setFormaPagamento(String formaPagamento) { this.formaPagamento = formaPagamento; }

    public Integer getParcelas() { return parcelas; }
    public void setParcelas(Integer parcelas) { this.parcelas = parcelas; }

    public Double getValorParcelas() { return valorParcelas; }
    public void setValorParcelas(Double valorParcelas) { this.valorParcelas = valorParcelas; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public byte[] getObservacao() { return observacao; }
    public void setObservacao(byte[] observacao) { this.observacao = observacao; }
}