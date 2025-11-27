package fahen.com.model;

public class CompraInsParcela {
    private Integer idParcela;
    private Integer compraInsId;   // chave estrangeira para compra_ins
    private Double valorParcela;
    private Integer numParcela;
    private String dataPagamento;
    private String status;

    // Getters e Setters
    public Integer getIdParcela() { return idParcela; }
    public void setIdParcela(Integer idParcela) { this.idParcela = idParcela; }

    public Integer getCompraInsId() { return compraInsId; }
    public void setCompraInsId(Integer compraInsId) { this.compraInsId = compraInsId; }

    public Double getValorParcela() { return valorParcela; }
    public void setValorParcela(Double valorParcela) { this.valorParcela = valorParcela; }

    public Integer getNumParcela() { return numParcela; }
    public void setNumParcela(Integer numParcela) { this.numParcela = numParcela; }

    public String getDataPagamento() { return dataPagamento; }
    public void setDataPagamento(String dataPagamento) { this.dataPagamento = dataPagamento; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}