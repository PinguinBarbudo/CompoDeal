package fahen.com.model;

public class Encomenda {
    private Integer idEncomenda;
    private Integer clienteId;       // chave estrangeira para Cliente
    private String dataEncomenda;
    private Double vlrEncomenda;
    private String status;
    private String dataEntrega;      // armazenado como TEXT (pode ser convertido para LocalDate)

    // Getters e Setters
    public Integer getIdEncomenda() { return idEncomenda; }
    public void setIdEncomenda(Integer idEncomenda) { this.idEncomenda = idEncomenda; }

    public Integer getClienteId() { return clienteId; }
    public void setClienteId(Integer clienteId) { this.clienteId = clienteId; }

    public String getDataEncomenda() { return dataEncomenda; }
    public void setDataEncomenda(String dataEncomenda) { this.dataEncomenda = dataEncomenda; }

    public Double getVlrEncomenda() { return vlrEncomenda; }
    public void setVlrEncomenda(Double vlrEncomenda) { this.vlrEncomenda = vlrEncomenda; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDataEntrega() { return dataEntrega; }
    public void setDataEntrega(String dataEntrega) { this.dataEntrega = dataEntrega; }
}