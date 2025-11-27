package fahen.com.model;

public class FormaPagamento {
    private Integer idForma;
    private String forma;
    private String tipo;

    // Getters e Setters
    public Integer getIdForma() { return idForma; }
    public void setIdForma(Integer idForma) { this.idForma = idForma; }

    public String getForma() { return forma; }
    public void setForma(String forma) { this.forma = forma; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
}