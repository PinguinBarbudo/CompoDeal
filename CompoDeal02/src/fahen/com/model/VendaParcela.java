package fahen.com.model;

public class VendaParcela {
    private Integer idParcela;
    private Integer vendaId;       // chave estrangeira para Venda
    private Double valorParcela;
    private Integer numParcela;
    private String dataPagamento;
    private String status;

    // Getters e Setters
    public Integer getIdParcela() { return idParcela; }
    public void setIdParcela(Integer idParcela) { this.idParcela = idParcela; }

    public Integer getVendaId() { return vendaId; }
    public void setVendaId(Integer vendaId) { this.vendaId = vendaId; }

    public Double getValorParcela() { return valorParcela; }
    public void setValorParcela(Double valorParcela) { this.valorParcela = valorParcela; }

    public Integer getNumParcela() { return numParcela; }
    public void setNumParcela(Integer numParcela) { this.numParcela = numParcela; }

    public String getDataPagamento() { return dataPagamento; }
    public void setDataPagamento(String dataPagamento) { this.dataPagamento = dataPagamento; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}