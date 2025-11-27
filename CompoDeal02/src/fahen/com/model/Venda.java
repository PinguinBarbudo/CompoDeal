package fahen.com.model;

public class Venda {
    private Integer idVenda;
    private Integer clienteId;          // chave estrangeira para Cliente
    private String status;
    private String dataVenda;
    private Double total;
    private Integer formaPagamentoId;   // chave estrangeira para FormaPagamento
    private Integer parcelas;
    private Double valorParcelas;
    private byte[] observacao;          // armazenado como BLOB

    // Getters e Setters
    public Integer getIdVenda() { return idVenda; }
    public void setIdVenda(Integer idVenda) { this.idVenda = idVenda; }

    public Integer getClienteId() { return clienteId; }
    public void setClienteId(Integer clienteId) { this.clienteId = clienteId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDataVenda() { return dataVenda; }
    public void setDataVenda(String dataVenda) { this.dataVenda = dataVenda; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }

    public Integer getFormaPagamentoId() { return formaPagamentoId; }
    public void setFormaPagamentoId(Integer formaPagamentoId) { this.formaPagamentoId = formaPagamentoId; }

    public Integer getParcelas() { return parcelas; }
    public void setParcelas(Integer parcelas) { this.parcelas = parcelas; }

    public Double getValorParcelas() { return valorParcelas; }
    public void setValorParcelas(Double valorParcelas) { this.valorParcelas = valorParcelas; }

    public byte[] getObservacao() { return observacao; }
    public void setObservacao(byte[] observacao) { this.observacao = observacao; }
}