package fahen.com.model;

public class Produto {
    private Integer idProduto;
    private String produto;
    private String descricao;
    private String tipo;
    private Double tamanhoPeso;
    private Integer quantidadeDisponivel;
    private Double custoExtra;
    private Double custoInsumo;
    private Double valorUnitario;
    private Double valorVenda;
    private Double lucro;
    private String status;
    private String imgPrincipal;

    // Getters e Setters
    public Integer getIdProduto() { return idProduto; }
    public void setIdProduto(Integer idProduto) { this.idProduto = idProduto; }

    public String getProduto() { return produto; }
    public void setProduto(String produto) { this.produto = produto; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public Double getTamanhoPeso() { return tamanhoPeso; }
    public void setTamanhoPeso(Double tamanhoPeso) { this.tamanhoPeso = tamanhoPeso; }

    public Integer getQuantidadeDisponivel() { return quantidadeDisponivel; }
    public void setQuantidadeDisponivel(Integer quantidadeDisponivel) { this.quantidadeDisponivel = quantidadeDisponivel; }

    public Double getCustoExtra() { return custoExtra; }
    public void setCustoExtra(Double custoExtra) { this.custoExtra = custoExtra; }

    public Double getCustoInsumo() { return custoInsumo; }
    public void setCustoInsumo(Double custoInsumo) { this.custoInsumo = custoInsumo; }

    public Double getValorUnitario() { return valorUnitario; }
    public void setValorUnitario(Double valorUnitario) { this.valorUnitario = valorUnitario; }

    public Double getValorVenda() { return valorVenda; }
    public void setValorVenda(Double valorVenda) { this.valorVenda = valorVenda; }

    public Double getLucro() { return lucro; }
    public void setLucro(Double lucro) { this.lucro = lucro; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getImgPrincipal() { return imgPrincipal; }
    public void setImgPrincipal(String imgPrincipal) { this.imgPrincipal = imgPrincipal; }
}